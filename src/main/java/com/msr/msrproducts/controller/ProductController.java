package com.msr.msrproducts.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.msr.msrproducts.model.Product;
import com.msr.msrproducts.repository.ProductRepository;
import com.msr.msrproducts.service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController {
	@Autowired
    private ProductService productService;
	@Autowired
    private ProductRepository productRepository;

    @GetMapping
    public List<Product> getProducts() {
        return productService.getAllProducts();
    }
    @PostMapping("/addproducts")
    public Product addProduct(@RequestBody Product product) {
        return productService.addProduct(product);
    }
   
    @GetMapping("/filter")
    public List<Product> filterByCategory(@RequestParam String category) {
        return productRepository.findByCategory(category);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        Optional<Product> product = productRepository.findById(id);
        return product.map(ResponseEntity::ok)
                      .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
