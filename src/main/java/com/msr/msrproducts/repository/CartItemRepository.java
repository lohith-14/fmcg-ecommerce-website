package com.msr.msrproducts.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.msr.msrproducts.model.CartItem;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
	CartItem findByProductId(Long productId);
}
