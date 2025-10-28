package com.kc.ecommerce.productservice.service.impl;

import com.kc.ecommerce.productservice.dto.ProductRequest;
import com.kc.ecommerce.productservice.dto.ProductResponse;
import com.kc.ecommerce.productservice.model.Product;
import com.kc.ecommerce.productservice.model.ProductCategory;
import com.kc.ecommerce.productservice.repository.ProductCategoryRepository;
import com.kc.ecommerce.productservice.repository.ProductRepository;
import com.kc.ecommerce.productservice.service.ProductService;
import com.kc.ecommerce.productservice.common.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ProductCategoryRepository categoryRepository;

    @Override @Transactional
    public ProductResponse createProduct(ProductRequest request) {
        ProductCategory category = categoryRepository
                .findByNameIgnoreCase(request.categoryName())
                .orElseGet(() -> categoryRepository.save(
                        ProductCategory.builder().name(request.categoryName()).build()
                ));

        Product product = Product.builder()
                .name(request.name())
                .price(request.price())
                .stock(request.stock())
                .category(category)
                .build();

        Product saved = productRepository.save(product);
        return new ProductResponse(saved.getId(), saved.getName(), saved.getPrice(), saved.getStock(), category.getName());
    }

    @Override
    public ProductResponse getProductById(Long id) {
        Product p = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product %d not found".formatted(id)));
        return new ProductResponse(p.getId(), p.getName(), p.getPrice(), p.getStock(), p.getCategory().getName());
    }
}
