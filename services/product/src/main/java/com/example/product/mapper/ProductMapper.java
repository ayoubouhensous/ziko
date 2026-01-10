package com.example.product.mapper;

import com.example.product.dto.ProductRequest;
import com.example.product.dto.ProductResponse;
import com.example.product.entity.Product;
import org.springframework.stereotype.Service;

@Service
public class ProductMapper {

    public  ProductResponse toProductResponse(Product product) {
        return new ProductResponse(product.getId(),product.getName(),product.getDescription(), product.getPrice(), product.getStock());
    }
    public Product toProduct(ProductRequest productRequest) {
        return Product.builder()
                .id(productRequest.id())
                .name(productRequest.name())
                .description(productRequest.description())
                .price(productRequest.price())
                .stock(productRequest.stock())
                .build();
    }
}
