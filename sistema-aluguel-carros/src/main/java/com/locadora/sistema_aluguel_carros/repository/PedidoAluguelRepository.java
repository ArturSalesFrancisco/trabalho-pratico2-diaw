package com.locadora.sistema_aluguel_carros.repository;

import com.locadora.sistema_aluguel_carros.model.PedidoAluguel;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface PedidoAluguelRepository extends MongoRepository<PedidoAluguel, String> {
    List<PedidoAluguel> findByClienteId(String clienteId);
}