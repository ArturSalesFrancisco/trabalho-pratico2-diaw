package com.locadora.sistema_aluguel_carros.service;

import com.locadora.sistema_aluguel_carros.model.Agente;
import com.locadora.sistema_aluguel_carros.model.ContratoCredito;
import com.locadora.sistema_aluguel_carros.model.PedidoAluguel;
import com.locadora.sistema_aluguel_carros.model.SituacaoCredito;
import com.locadora.sistema_aluguel_carros.model.TipoAgente;
import com.locadora.sistema_aluguel_carros.repository.AgenteRepository;
import com.locadora.sistema_aluguel_carros.repository.ContratoCreditoRepository;
import com.locadora.sistema_aluguel_carros.repository.PedidoAluguelRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.List;

@Service
public class ContratoCreditoService {

    private final ContratoCreditoRepository creditoRepository;
    private final PedidoAluguelRepository pedidoRepository;
    private final AgenteRepository agenteRepository;

    public ContratoCreditoService(ContratoCreditoRepository creditoRepository,
                                  PedidoAluguelRepository pedidoRepository,
                                  AgenteRepository agenteRepository) {
        this.creditoRepository = creditoRepository;
        this.pedidoRepository = pedidoRepository;
        this.agenteRepository = agenteRepository;
    }

    public List<ContratoCredito> listarTodos() {
        return creditoRepository.findAll();
    }

    public ContratoCredito criar(ContratoCredito credito) {
        if (credito.getId() != null && credito.getId().isBlank()) {
            credito.setId(null);
        }

        PedidoAluguel pedido = pedidoRepository.findById(credito.getPedidoId())
                .orElseThrow(() -> new IllegalArgumentException("Pedido de aluguel não encontrado."));

        Agente agente = agenteRepository.findById(credito.getBancoId())
                .orElseThrow(() -> new IllegalArgumentException("Agente/banco não encontrado."));

        if (agente.getTipo() != TipoAgente.BANCO) {
            throw new IllegalArgumentException("Um contrato de crédito deve ser concedido por um agente do tipo BANCO.");
        }

        if (credito.getValorFinanciado() == null || credito.getValorFinanciado().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("O valor financiado deve ser maior que zero.");
        }

        if (credito.getPrazoMeses() == null || credito.getPrazoMeses() <= 0) {
            throw new IllegalArgumentException("O prazo deve ser maior que zero.");
        }

        String resumo = pedido.getClienteNome() + " — " + pedido.getModeloCarro() + " (R$ " + pedido.getValorTotal() + ")";
        credito.setPedidoResumo(resumo);
        credito.setBancoId(agente.getId());
        credito.setBancoNome(agente.getNome());
        credito.setValorFinanciado(credito.getValorFinanciado().setScale(2, RoundingMode.HALF_UP));
        if (credito.getSituacao() == null) {
            credito.setSituacao(SituacaoCredito.EM_ANALISE);
        }
        credito.setDataCriacao(LocalDate.now());

        return creditoRepository.save(credito);
    }

    public ContratoCredito atualizarSituacao(String id, SituacaoCredito situacao) {
        ContratoCredito credito = creditoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Contrato de crédito não encontrado."));
        credito.setSituacao(situacao);
        return creditoRepository.save(credito);
    }

    public void excluir(String id) {
        if (!creditoRepository.existsById(id)) {
            throw new IllegalArgumentException("Contrato de crédito não encontrado.");
        }
        creditoRepository.deleteById(id);
    }
}