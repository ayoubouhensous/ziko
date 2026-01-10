package com.example.commande.service;

import com.example.commande.dto.CommandeRequest;
import com.example.commande.dto.CommandeResponse;
import com.example.commande.repository.CommandeRepository;

import java.util.List;

public interface CommandeService {
    CommandeResponse createCommande(CommandeRequest request);
    List<CommandeResponse> getCommandesByClient(String clientId);
}
