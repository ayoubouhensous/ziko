package com.example.commande.repository;

import com.example.commande.entity.Command;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CommandeRepository extends MongoRepository<Command, String> {

    List<Command> findByClientId(String clientId);
}
