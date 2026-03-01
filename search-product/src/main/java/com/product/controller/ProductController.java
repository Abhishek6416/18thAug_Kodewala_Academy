package com.product.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.product.entity.ProductEntity;
import com.product.service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController {
	
	@Autowired
    ProductService productService;
	
	
	@GetMapping("/search")
	public ProductEntity searchProduct(@RequestParam String name) {
		
		System.out.println("ProductController::::::Starting>>>>>>");
		
		System.out.println("ProductController.searchProduct()");
		return productService.searchProduct(name);
	}

}
