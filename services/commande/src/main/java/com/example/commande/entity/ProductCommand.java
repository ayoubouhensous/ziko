package com.example.commande.entity;

import lombok.Data;

@Data
public class ProductCommand {
    private Long idProduct;
    private String name;
    private int quantity;

}
