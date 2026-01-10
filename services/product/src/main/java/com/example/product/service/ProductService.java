package com.example.product.service;

import com.example.product.dto.ProductRequest;
import com.example.product.dto.ProductResponse;
import com.example.product.entity.Product;

import java.util.List;

public interface ProductService {
    List<ProductResponse> findAll();
    ProductResponse findById(Long id);
    ProductResponse save(ProductRequest productRequest);
    ProductResponse update(Long id ,ProductRequest productRequest);
    void delete(Long id);
    ProductResponse updateStock(Long id, int newStock);

}
