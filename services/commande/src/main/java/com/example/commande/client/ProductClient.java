package com.example.commande.client;

import com.example.commande.dto.ProductResponseDto;
import com.example.commande.dto.UpdateStockRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "PRODUCT-SERVICE",configuration = FeignClientConfig.class)
public interface ProductClient {

    @GetMapping("/products/{id}")
    ProductResponseDto getProductById(@PathVariable("id") Long id);

    @PutMapping("/products/{id}/stock")
    void updateProductStock(@PathVariable("id") Long id, @RequestBody UpdateStockRequest request);

}