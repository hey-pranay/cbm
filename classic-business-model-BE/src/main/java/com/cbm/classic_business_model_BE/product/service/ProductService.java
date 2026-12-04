package com.cbm.classic_business_model_BE.product.service;

import com.cbm.classic_business_model_BE.product.entity.Product;
import com.cbm.classic_business_model_BE.product.dto.ProductDTO;
import com.cbm.classic_business_model_BE.product.repository.ProductRepository;

import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Page<ProductDTO> getAllProducts(int page) {

        if (page < 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Page number cannot be negative"
            );
        }

        Pageable pageable = PageRequest.of(page, 10);

        Page<Product> products =
                productRepository.findAllByOrderByProductCodeAsc(pageable);

        return products.map(product -> new ProductDTO(
                product.getProductCode(),
                product.getProductName(),
                product.getProductLine(),
                product.getBuyPrice()
        ));
    }
}