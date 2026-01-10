package com.example.commande.service;

import com.example.commande.client.ProductClient;
import com.example.commande.dto.CommandeRequest;
import com.example.commande.dto.CommandeResponse;
import com.example.commande.dto.ProductResponseDto;
import com.example.commande.dto.UpdateStockRequest;
import com.example.commande.entity.Command;
import com.example.commande.entity.CommandStatu;
import com.example.commande.entity.ProductCommand;
import com.example.commande.mapper.CommandMapper;
import com.example.commande.repository.CommandeRepository;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CommandeServiceImpl implements CommandeService {


    private CommandeRepository commandeRepository;
    private ProductClient productClient;
    private CommandMapper commandMapper;

    public CommandeServiceImpl(CommandeRepository commandeRepository, ProductClient productClient , CommandMapper commandMapper) {
        this.commandeRepository = commandeRepository;
        this.productClient = productClient;
        this.commandMapper = commandMapper;
    }

    @Override
    public CommandeResponse createCommande(CommandeRequest request) {
        double montantTotal = 0;

        for (ProductCommand pc : request.products()) {
            ProductResponseDto product = productClient.getProductById(pc.getIdProduct());

            if (product.stock() < pc.getQuantity()) {
                throw new RuntimeException("Stock insuffisant pour le produit " + product.name());
            }

            int newStock = product.stock() - pc.getQuantity();
            productClient.updateProductStock(pc.getIdProduct(), new UpdateStockRequest(newStock));

            pc.setName(product.name());
            montantTotal += product.price() * pc.getQuantity();
        }

        Command commande = new Command();
        commande.setDateCommande(new Date());
        commande.setStatut(CommandStatu.EN_ATTENTE);
        commande.setMontantTotal(montantTotal);
        commande.setProducts(request.products());
        commande.setClientId(request.clientId());


        Command saved = commandeRepository.save(commande);

        CommandeResponse response = commandMapper.tocommandeResponse(saved);

        return response;
    }

    @Override
    public List<CommandeResponse> getCommandesByClient(String clientId) {
        List<Command> command = commandeRepository.findByClientId(clientId);
        return command.stream().map(commandMapper::tocommandeResponse).collect(Collectors.toList());
    }
}
