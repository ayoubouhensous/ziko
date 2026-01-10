package com.example.commande.dto;

import com.example.commande.entity.CommandStatu;
import com.example.commande.entity.ProductCommand;

import java.util.Date;
import java.util.List;

public record CommandeResponse(String id, Date dateCommande, CommandStatu statut, double montantTotal, List<ProductCommand> products,String clientId) {
}
