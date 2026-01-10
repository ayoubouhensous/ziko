package com.example.product.dto;

public record ProductRequest(Long id , String name, String description, Double price,int stock) {
}
