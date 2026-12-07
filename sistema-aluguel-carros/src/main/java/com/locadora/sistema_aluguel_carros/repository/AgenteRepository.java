package com.locadora.sistema_aluguel_carros.repository;

import com.locadora.sistema_aluguel_carros.model.Agente;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface AgenteRepository extends MongoRepository<Agente, String> {
}