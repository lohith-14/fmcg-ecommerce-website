package com.msr.msrproducts.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.msr.msrproducts.model.CartItem;
import com.msr.msrproducts.service.CartItemService;

@RestController
@RequestMapping("/api/cart")
public class CartItemController {
	 @Autowired
	    private CartItemService cartItemService;

	    @GetMapping
	    public List<CartItem> getCartItems() {
	        return cartItemService.getCartItems();
	    }

	    @PostMapping("/add")
	    public ResponseEntity<CartItem> addToCart(@RequestParam Long productId, @RequestParam int quantity) {
	        CartItem item = cartItemService.addToCart(productId, quantity);
	        return ResponseEntity.ok(item);
	    }

	    @PostMapping("/buy")
	    public String buyItems() {
	        cartItemService.clearCart();
	        return "Purchase successful!";
	    }
	    @PostMapping("/remove")
	    public ResponseEntity<Void> removeFromCart(@RequestParam Long productId) {
	        cartItemService.removeFromCart(productId);
	        return ResponseEntity.ok().build();
	    }
}
