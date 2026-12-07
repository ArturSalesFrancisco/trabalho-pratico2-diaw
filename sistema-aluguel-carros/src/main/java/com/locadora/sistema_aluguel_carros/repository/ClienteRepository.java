package com.locadora.sistema_aluguel_carros.repository;

import com.locadora.sistema_aluguel_carros.model.Cliente;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ClienteRepository extends MongoRepository<Cliente, String> {
}