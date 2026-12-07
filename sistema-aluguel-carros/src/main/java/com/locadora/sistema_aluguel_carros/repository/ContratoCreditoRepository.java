package com.locadora.sistema_aluguel_carros.repository;

import com.locadora.sistema_aluguel_carros.model.ContratoCredito;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface ContratoCreditoRepository extends MongoRepository<ContratoCredito, String> {
    List<ContratoCredito> findByPedidoId(String pedidoId);
}