package com.elevatemartcartservice.repository;

import com.elevatemartcartservice.domain.CartProduct;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CartProductRepository extends JpaRepository<CartProduct,Long> {
    Optional<CartProduct> findByProductSkuAndCartId(String sku,Long cartId);
    Optional<CartProduct> findByProductSkuAndCartIdAndUsername(String sku,Long cartId,String username);
}
