package com.elevatemartcartservice.service;


import com.elevatemartcartservice.domain.Cart;
import com.elevatemartcartservice.domain.CartProduct;

import java.util.Optional;

public interface CartProductService {
    Optional<CartProduct> findByProductSkuAndCartId(String sku, Long cartId);
    CartProduct findByProductSkuAndUsernameAndCartId(String sku,String username,Long cartId);
    CartProduct findByCartProductId(Long id);
    CartProduct delete(CartProduct cartProduct);
    CartProduct update(CartProduct cartProduct);
}
