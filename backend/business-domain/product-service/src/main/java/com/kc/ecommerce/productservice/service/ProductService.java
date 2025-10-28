package com.kc.ecommerce.productservice.service;

import com.kc.ecommerce.productservice.dto.ProductRequest;
import com.kc.ecommerce.productservice.dto.ProductResponse;

public interface ProductService {
    ProductResponse createProduct(ProductRequest request);
    ProductResponse getProductById(Long id);
}
