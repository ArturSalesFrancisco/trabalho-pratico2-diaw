package com.locadora.sistema_aluguel_carros.service;

import com.locadora.sistema_aluguel_carros.model.Cliente;
import com.locadora.sistema_aluguel_carros.model.RendimentoEmpregador;
import com.locadora.sistema_aluguel_carros.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public List<Cliente> listarTodos() {
        return clienteRepository.findAll();
    }

    public Cliente buscarPorId(String id) {
        return clienteRepository.findById(id).orElse(null);
    }

    public Cliente salvar(Cliente cliente) {
        List<RendimentoEmpregador> validos = new ArrayList<>();
        if (cliente.getRendimentos() != null) {
            for (RendimentoEmpregador r : cliente.getRendimentos()) {
                if (r != null && r.getEntidadeEmpregadora() != null && !r.getEntidadeEmpregadora().isBlank() && r.getValorRendimento() != null) {
                    if (r.getValorRendimento() < 0) {
                        throw new IllegalArgumentException("O valor do rendimento não pode ser negativo.");
                    }
                    validos.add(new RendimentoEmpregador(r.getEntidadeEmpregadora().trim(), r.getValorRendimento()));
                }
            }
        }

        if (validos.size() > 3) {
            throw new IllegalArgumentException("Um cliente pode possuir no máximo 3 vínculos de empregador/rendimento.");
        }

        cliente.setRendimentos(validos);
        return clienteRepository.save(cliente);
    }

    public void excluir(String id) {
        clienteRepository.deleteById(id);
    }
}