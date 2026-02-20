package com.zest.productapi.service.impl;

import com.zest.productapi.dto.ProductRequest;
import com.zest.productapi.dto.ProductResponse;
import com.zest.productapi.entity.Product;
import com.zest.productapi.exception.ResourceNotFoundException;
import com.zest.productapi.repository.ProductRepository;
import com.zest.productapi.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Override
    public ProductResponse createProduct(ProductRequest request) {

        Product product = Product.builder()
                .productName(request.getProductName())
                .createdBy(request.getCreatedBy())
                .createdOn(LocalDateTime.now())
                .build();

        Product saved = productRepository.save(product);

        return mapToResponse(saved);
    }

    @Override
    public ProductResponse getProductById(Integer id) {

        Product product = productRepository.findById(id)
        		.orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        return mapToResponse(product);
    }

    @Override
    public Page<ProductResponse> getAllProducts(Pageable pageable) {

        return productRepository.findAll(pageable)
                .map(this::mapToResponse);
    }

    @Override
    public ProductResponse updateProduct(Integer id, ProductRequest request) {

        Product existing = productRepository.findById(id)
        		.orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        existing.setProductName(request.getProductName());
        existing.setModifiedBy(request.getCreatedBy()); // you may change later
        existing.setModifiedOn(LocalDateTime.now());

        Product updated = productRepository.save(existing);

        return mapToResponse(updated);
    }

    @Override
    public void deleteProduct(Integer id) {

        Product existing = productRepository.findById(id)
        		.orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        productRepository.delete(existing);
    }

    private ProductResponse mapToResponse(Product product) {
        return ProductResponse.builder()
                .id(product.getId())
                .productName(product.getProductName())
                .createdBy(product.getCreatedBy())
                .createdOn(product.getCreatedOn())
                .modifiedBy(product.getModifiedBy())
                .modifiedOn(product.getModifiedOn())
                .build();
    }
}
