package com.example.commande.mapper;

import com.example.commande.dto.CommandeResponse;
import com.example.commande.entity.Command;
import org.springframework.stereotype.Service;

@Service
public class CommandMapper {

    public CommandeResponse tocommandeResponse(Command commande){
        return new CommandeResponse(commande.getId(),commande.getDateCommande(),commande.getStatut(),commande.getMontantTotal(),commande.getProducts(), commande.getClientId());
    }

}
