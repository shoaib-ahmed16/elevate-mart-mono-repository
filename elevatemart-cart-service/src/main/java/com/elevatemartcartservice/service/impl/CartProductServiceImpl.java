package com.elevatemartcartservice.service.impl;

import com.elevatemartcartservice.domain.CartProduct;
import com.elevatemartcartservice.repository.CartProductRepository;
import com.elevatemartcartservice.service.CartProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CartProductServiceImpl implements CartProductService {

    @Autowired
    private CartProductRepository repository;

    @Override
    public Optional<CartProduct> findByProductSkuAndCartId(String sku, Long cartId) {
        return repository.findByProductSkuAndCartId(sku, cartId);
    }

    @Override
    public CartProduct findByProductSkuAndUsernameAndCartId(String sku, String username, Long cartId) {
        return repository.findByProductSkuAndCartIdAndUsername(sku,cartId,username).orElseThrow(()-> new RuntimeException("No Product detail find by Sku: "+sku));

    }

    @Override
    public CartProduct findByCartProductId(Long id) {
        return  repository.findById(id).orElseThrow(()-> new RuntimeException("No Product detail find by Id: "+id));
    }


    @Override
    public CartProduct delete(CartProduct cartProduct) {
        repository.delete(cartProduct);
        return cartProduct;
    }
    @Override
    public CartProduct update(CartProduct cartProduct) {
        cartProduct.setCart(null);
        return repository.save(cartProduct);
    }
}
