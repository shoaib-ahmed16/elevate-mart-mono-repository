package com.elevatemartcartservice.service.impl;

import com.elevatemartcartservice.domain.Cart;
import com.elevatemartcartservice.domain.CartProduct;
import com.elevatemartcartservice.dto.Product;
import com.elevatemartcartservice.dto.enums.CartStatus;
import com.elevatemartcartservice.dto.enums.Constants;
import com.elevatemartcartservice.exception.*;
import com.elevatemartcartservice.repository.CartProductRepository;
import com.elevatemartcartservice.repository.CartRepository;
import com.elevatemartcartservice.service.CartProductService;
import com.elevatemartcartservice.service.CartService;
import com.elevatemartcartservice.service.ProductFindFeignClient;
import com.elevatemartcartservice.utils.Calculator;
import com.elevatemartcartservice.utils.ProductFetch;
import jakarta.persistence.Transient;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

@Slf4j
@Service
public class CartServiceImpl implements CartService {
    @Autowired
    private ProductFindFeignClient callRouter;
    @Autowired
    private CartRepository cartRepo;

    @Autowired
    private CartProductService cartProductService;

    private double taxAmount;

    private double totalAmount;
    @Autowired
    private Calculator cal;
    private final List<CartStatus> status= List.of(CartStatus.INITIALIZED,CartStatus.PENDING);

    @Transactional
    @Override
    public String addToCart(CartProduct cartProduct) {
        try {
            ExecutorService service = Executors.newCachedThreadPool();
            Future<Product> futureProduct = service.submit(new ProductFetch(cartProduct.getProductSku(), callRouter));
            service.shutdown();
            Optional<Cart> optionalCart = cartRepo.findByUsernameAndStatusIn(cartProduct.getUsername(), status);
            Cart cart = optionalCart.orElseGet(() ->new Cart(cartProduct.getUsername()));
            Product product = futureProduct.get();
            if (product == null) {
                throw new ProductServiceSkuProductNotFound("No Product found for the Product sku: " + cartProduct.getProductSku());
            }
            int quantity = cartProduct.getQuantity();
            taxAmount = cal.doubleToIntMultiply(cal.taxCalculation(product), quantity);
            totalAmount = cal.doubleToIntMultiply(product.getPrice(), quantity);
            cart.setTaxAmount(cart.getTaxAmount() + taxAmount);
            cart.setSubTotal(cart.getSubTotal() + totalAmount);
            cart.setTotal(cart.getTotal() + totalAmount + taxAmount);
            cart.setCountryCode(Constants.COUNTRY.getStr());
            cart.setTotalQuantity(cart.getTotalQuantity() + quantity);
            cart.addProduct(cartProduct);
            cart.setStatus(CartStatus.PENDING);
            cartRepo.save(cart);
            return String.format("Product with SKU '%s' is removed successfully.", cartProduct.getProductSku());
        } catch (ProductServiceException | ProductServiceSkuProductNotFound exc) {
            throw exc;
        } catch (Exception exc) {
            throw new CartAddUnknownServerError(exc.getMessage());
        }
    }

    @Transactional
    @Override
    public String removeFromCart(CartProduct cartProduct) {
        try {
            ExecutorService service = Executors.newCachedThreadPool();
            Future<Product> futureProduct = service.submit(new ProductFetch(cartProduct.getProductSku(), callRouter));
            service.shutdown();
            Cart updateCart = cartRepo.findByUsernameAndStatusIn(cartProduct.getUsername(), status)
                                        .orElseThrow(() ->
                                                new CartNotFoundException("No Cart found for user: " + cartProduct.getUsername()));
            CartProduct exisitingCartProduct=cartProductService.findByProductSkuAndCartId(cartProduct.getProductSku(),updateCart.getId())
                                        .orElseThrow(() ->
                                                new CartProductNotFoundException(String.format("No Cart Product found for product sku: %s and cart Id: %s",
                                                        cartProduct.getProductSku(), updateCart.getId())));
            exisitingCartProduct.setCart(null);
            Product product = futureProduct.get();
            if (Objects.isNull(product)) {
                throw new ProductServiceSkuProductNotFound("No Product found for the Product sku: " + cartProduct.getProductSku());
            }
            taxAmount = cal.doubleToIntMultiply(cal.taxCalculation(product), exisitingCartProduct.getQuantity());
            totalAmount = cal.doubleToIntMultiply(product.getPrice(), exisitingCartProduct.getQuantity());
            updateCart.setTaxAmount(cal.subtract(updateCart.getTaxAmount(), taxAmount));
            updateCart.setSubTotal(cal.subtract(updateCart.getSubTotal(), totalAmount));
            updateCart.setTotal(cal.add(updateCart.getSubTotal(),updateCart.getTaxAmount()));
            updateCart.setStatus(CartStatus.PENDING);
            updateCart.setCountryCode(Constants.COUNTRY.getStr());
            updateCart.setTotalQuantity(cal.subtractInts(updateCart.getTotalQuantity(), exisitingCartProduct.getQuantity()));
            cartProductService.update(exisitingCartProduct);
            updateCart.removeProduct(exisitingCartProduct);
            cartRepo.save(updateCart);
            return String.format("Product with SKU '%s' is removed successfully.", cartProduct.getProductSku());
        } catch (CartNotFoundException | ProductServiceSkuProductNotFound exc) {
            throw exc;
        } catch (Exception exc) {
            throw new CartAddUnknownServerError(exc.getMessage());
        }
    }

    @Override
    public String updateToCart(CartProduct cartProduct) {
        try {
            ExecutorService service = Executors.newCachedThreadPool();
            Future<Product> futureProduct = service.submit(new ProductFetch(cartProduct.getProductSku(), callRouter));
            service.shutdown();

            Cart updateCart = cartRepo.findByUsernameAndStatusIn(cartProduct.getUsername(), status)
                                        .orElseThrow(() -> new CartNotFoundException("No Cart found for user: " + cartProduct.getUsername()));
            Product product = futureProduct.get();
            if (product == null) {
                throw new ProductServiceSkuProductNotFound("No Product found for the Product sku: " + cartProduct.getProductSku());
            }

            CartProduct existingCartProduct = updateCart.getProducts().stream()
                    .filter(prod -> prod.getProductSku().equals(cartProduct.getProductSku()))
                    .findFirst()
                    .orElseThrow(() -> new CartProductNotFoundException("No Cart Product found for the Product sku: " + cartProduct.getProductSku()));

            int quantityDifference = cartProduct.getQuantity() - existingCartProduct.getQuantity();

            double taxAmountPerItem = cal.taxCalculation(product);
            double totalAmountPerItem = product.getPrice();
            updateCart.getProducts().remove(existingCartProduct);
            cartProduct.setCart(updateCart);
            updateCart.getProducts().add(cartProduct);
            updateCart.setTaxAmount(updateCart.getTaxAmount() + (taxAmountPerItem * quantityDifference));
            updateCart.setSubTotal(updateCart.getSubTotal() + (totalAmountPerItem * quantityDifference));
            updateCart.setTotal(updateCart.getTotal() + ((totalAmountPerItem + taxAmountPerItem) * quantityDifference));
            updateCart.setStatus(CartStatus.PENDING);
            updateCart.setCountryCode(Constants.COUNTRY.getStr());
            updateCart.setTotalQuantity(cartProduct.getQuantity());
            cartRepo.save(updateCart);
            return String.format("Product with SKU '%s' and Quantity '%s' is update successfully.", cartProduct.getProductSku(),cartProduct.getQuantity());
        } catch (CartNotFoundException | ProductServiceSkuProductNotFound | CartProductNotFoundException exc) {
            throw exc;
        } catch (ProductServiceException | InterruptedException | ExecutionException exc) {
            throw new CartAddUnknownServerError(exc.getMessage());
        }
    }

}
