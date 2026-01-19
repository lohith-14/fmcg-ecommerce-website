package com.msr.msrproducts.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.msr.msrproducts.model.Product;

public interface ProductRepository extends JpaRepository<Product,Long> {
	List<Product> findByCategory(String category);
}
