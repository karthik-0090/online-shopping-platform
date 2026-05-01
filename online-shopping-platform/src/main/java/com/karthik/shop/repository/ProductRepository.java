package com.karthik.shop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.karthik.shop.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
	
}