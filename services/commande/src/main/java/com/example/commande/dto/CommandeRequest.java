package com.example.commande.dto;

import com.example.commande.entity.ProductCommand;

import java.util.List;

public record CommandeRequest(String clientId, List<ProductCommand> products) {
}
