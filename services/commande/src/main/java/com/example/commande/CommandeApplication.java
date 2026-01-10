package com.example.commande;

import com.example.commande.dto.CommandeRequest;
import com.example.commande.dto.CommandeResponse;
import com.example.commande.entity.Command;
import com.example.commande.entity.CommandStatu;
import com.example.commande.entity.ProductCommand;
import com.example.commande.mapper.CommandMapper;
import com.example.commande.repository.CommandeRepository;
import com.example.commande.service.CommandeService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

import java.util.Date;
import java.util.List;

@SpringBootApplication
@EnableFeignClients
public class CommandeApplication {

    public static void main(String[] args) {
        SpringApplication.run(CommandeApplication.class, args);
    }

    @Bean
    CommandLineRunner initCommandes(CommandeRepository commandeRepository, CommandeService commandeService, CommandMapper commandMapper) {

        return args -> {

            if (commandeRepository.count() == 0) {

                ProductCommand p1 = new ProductCommand();
                p1.setIdProduct(1L);
                p1.setName("Ordinateur portable");
                p1.setQuantity(2);

                ProductCommand p2 = new ProductCommand();
                p2.setIdProduct(2L);
                p2.setName("Souris");
                p2.setQuantity(1);

                CommandeResponse commander = commandeService.createCommande(new CommandeRequest("clientId",List.of(p1,p2)));
                Command command = new Command(commander.id(),commander.dateCommande(),commander.statut(),commander.montantTotal(),commander.products(),"client123");

                commandeRepository.save(command);

                System.out.println("✅ Commande initiale créée avec succès");
            }
        };
    }


}
