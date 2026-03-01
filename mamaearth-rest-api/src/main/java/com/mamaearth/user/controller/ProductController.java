package com.mamaearth.user.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.mamaearth.user.controller.request.ProductRequest;
import com.mamaearth.user.controller.response.ProductResponse;
import com.mamaearth.user.service.ProductService;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    // CREATE PRODUCT
    @PostMapping
    public ProductResponse createProduct(
            @RequestBody ProductRequest request) {
        return productService.createProduct(request);
    }

    // SEARCH PRODUCT
    @GetMapping("/search")
    public List<ProductResponse> searchProduct(
            @RequestParam("productName") String productName) {

        return productService.searchProduct(productName);
    }

}
