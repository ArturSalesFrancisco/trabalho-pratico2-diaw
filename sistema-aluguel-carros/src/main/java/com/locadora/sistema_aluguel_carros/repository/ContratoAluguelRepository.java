package com.locadora.sistema_aluguel_carros.repository;

import com.locadora.sistema_aluguel_carros.model.ContratoAluguel;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface ContratoAluguelRepository extends MongoRepository<ContratoAluguel, String> {
    Optional<ContratoAluguel> findByPedidoId(String pedidoId);
}