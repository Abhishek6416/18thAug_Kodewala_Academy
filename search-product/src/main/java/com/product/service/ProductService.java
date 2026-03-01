package com.product.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.product.entity.ProductEntity;
import com.product.repository.ProductRepository;

@Service
public class ProductService {
	
	@Autowired
	ProductRepository productRepository;
	
	
	@Cacheable(value = "products", key = "#name")
	public ProductEntity searchProduct(String name) {
		
		System.out.println("ProductService.searchProduct() FETCHING FROM DATABASE");
		
		return productRepository.findByName(name)
				.orElseThrow(() -> new RuntimeException("Product NOT FOUND"));
	}
}