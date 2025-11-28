package com.example.product.service;

import com.example.product.dto.ProductRequestDTO;
import com.example.product.model.Product;

import java.util.List;

public interface ProductService {
    Product createProduct(ProductRequestDTO productRequestDTO);
    Product updateProduct(Long id, ProductRequestDTO productRequestDTO);
    void deleteProduct(Long id);
    Product getProductById(Long id);
    List<Product> getProductList();
}
