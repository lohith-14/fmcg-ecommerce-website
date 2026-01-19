package com.msr.msrproducts.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.msr.msrproducts.model.CartItem;
import com.msr.msrproducts.model.Product;
import com.msr.msrproducts.repository.CartItemRepository;
import com.msr.msrproducts.repository.ProductRepository;

@Service
public class CartItemService {
	@Autowired
	private CartItemRepository cartItemRepository;
	@Autowired
    private ProductRepository productRepo;

	public List<CartItem> getCartItems() {
        return cartItemRepository.findAll();
    }

    // Add product to cart with quantity
    public CartItem addToCart(Long productId, int quantity) {
        // Fetch product to check availability
        Product product = productRepo.findById(productId)
            .orElseThrow(() -> new RuntimeException("Product not found"));

        if (quantity > product.getQuantity()) {
            throw new RuntimeException("Requested quantity exceeds available stock");
        }

        // Check if item is already in cart
        CartItem existingItem = cartItemRepository.findByProductId(productId);

        if (existingItem != null) {
            // Update quantity
            int updatedQty = existingItem.getQuantity() + quantity;
            if (updatedQty > product.getQuantity()) {
                throw new RuntimeException("Total quantity exceeds available stock");
            }
            existingItem.setQuantity(updatedQty);
            return cartItemRepository.save(existingItem);
        } else {
            // Add new cart item
            CartItem cartItem = new CartItem();
            cartItem.setProductId(productId);
            cartItem.setQuantity(quantity);
            return cartItemRepository.save(cartItem);
        }
    }

    // Clear the cart after purchase
    public void clearCart() {
        cartItemRepository.deleteAll();
    }
    public void removeFromCart(Long productId) {
        CartItem item = cartItemRepository.findByProductId(productId);
        if (item != null) {
            cartItemRepository.delete(item);
        }
    }
}
