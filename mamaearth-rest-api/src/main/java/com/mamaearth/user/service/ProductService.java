package com.mamaearth.user.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mamaearth.user.controller.request.ProductRequest;
import com.mamaearth.user.controller.response.ProductResponse;
import com.mamaearth.user.entity.ProductEntity;
import com.mamaearth.user.repository.ProductRepository;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    // CREATE PRODUCT
    public ProductResponse createProduct(ProductRequest request) {

        if (productRepository.existsByProductName(request.getProductName())) {
            throw new RuntimeException("Product already exists");
        }

        ProductEntity entity = new ProductEntity();
        entity.setProductName(request.getProductName());
        entity.setPrice(request.getPrice());
        entity.setCategory(request.getCategory());
        entity.setDescription(request.getDescription());

        productRepository.saveProduct(entity);

        return mapToResponse(entity);
    }

    // SEARCH PRODUCT
    public List<ProductResponse> searchProduct(String productName) {

        List<ProductEntity> products =
                productRepository.findByProductName(productName);

        return products.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private ProductResponse mapToResponse(ProductEntity entity) {
        ProductResponse response = new ProductResponse();
        response.setId(entity.getId());
        response.setProductName(entity.getProductName());
        response.setPrice(entity.getPrice());
        response.setCategory(entity.getCategory());
        response.setDescription(entity.getDescription());
        return response;
    }
}
