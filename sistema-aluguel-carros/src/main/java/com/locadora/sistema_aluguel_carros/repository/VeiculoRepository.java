package com.locadora.sistema_aluguel_carros.repository;

import com.locadora.sistema_aluguel_carros.model.StatusVeiculo;
import com.locadora.sistema_aluguel_carros.model.Veiculo;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface VeiculoRepository extends MongoRepository<Veiculo, String> {
    List<Veiculo> findByStatus(StatusVeiculo status);
}