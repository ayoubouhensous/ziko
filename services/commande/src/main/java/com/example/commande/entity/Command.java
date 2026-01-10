package com.example.commande.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;
import java.util.List;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "commands")
public class Command {

    @Id
    private String id;
    private Date dateCommande;
    private CommandStatu statut;
    private double montantTotal;
    private List<ProductCommand> products;

    private String clientId;

}
