package com.locadora.sistema_aluguel_carros.service;

import com.locadora.sistema_aluguel_carros.model.Agente;
import com.locadora.sistema_aluguel_carros.model.Cliente;
import com.locadora.sistema_aluguel_carros.model.ContratoAluguel;
import com.locadora.sistema_aluguel_carros.model.PedidoAluguel;
import com.locadora.sistema_aluguel_carros.model.RendimentoEmpregador;
import com.locadora.sistema_aluguel_carros.model.StatusContrato;
import com.locadora.sistema_aluguel_carros.model.StatusPedido;
import com.locadora.sistema_aluguel_carros.model.StatusVeiculo;
import com.locadora.sistema_aluguel_carros.model.Veiculo;
import com.locadora.sistema_aluguel_carros.repository.AgenteRepository;
import com.locadora.sistema_aluguel_carros.repository.ClienteRepository;
import com.locadora.sistema_aluguel_carros.repository.ContratoAluguelRepository;
import com.locadora.sistema_aluguel_carros.repository.PedidoAluguelRepository;
import com.locadora.sistema_aluguel_carros.repository.VeiculoRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class PedidoAluguelService {

    private final PedidoAluguelRepository pedidoRepository;
    private final ClienteRepository clienteRepository;
    private final ContratoAluguelRepository contratoRepository;
    private final VeiculoRepository veiculoRepository;
    private final AgenteRepository agenteRepository;

    public PedidoAluguelService(PedidoAluguelRepository pedidoRepository,
                                ClienteRepository clienteRepository,
                                ContratoAluguelRepository contratoRepository,
                                VeiculoRepository veiculoRepository,
                                AgenteRepository agenteRepository) {
        this.pedidoRepository = pedidoRepository;
        this.clienteRepository = clienteRepository;
        this.contratoRepository = contratoRepository;
        this.veiculoRepository = veiculoRepository;
        this.agenteRepository = agenteRepository;
    }

    public List<PedidoAluguel> listarTodos() {
        return pedidoRepository.findAll();
    }

    public PedidoAluguel criarPedido(PedidoAluguel pedido) {
        if (pedido.getDataInicio() == null || pedido.getDataFim() == null
                || !pedido.getDataFim().isAfter(pedido.getDataInicio())) {
            throw new IllegalArgumentException("A data final deve ser posterior à data inicial.");
        }

        Cliente cliente = clienteRepository.findById(pedido.getClienteId())
                .orElseThrow(() -> new IllegalArgumentException("Cliente não encontrado para o pedido."));

        Veiculo veiculo = veiculoRepository.findById(pedido.getVeiculoId())
                .orElseThrow(() -> new IllegalArgumentException("Veículo não encontrado para o pedido."));

        if (veiculo.getStatus() != StatusVeiculo.DISPONIVEL) {
            throw new IllegalArgumentException("O veículo selecionado não está disponível.");
        }

        BigDecimal diaria = (pedido.getValorDiaria() != null && pedido.getValorDiaria().compareTo(BigDecimal.ZERO) > 0)
                ? pedido.getValorDiaria()
                : veiculo.getValorDiaria();

        if (diaria == null || diaria.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("O valor da diária deve ser maior que zero.");
        }

        long dias = ChronoUnit.DAYS.between(pedido.getDataInicio(), pedido.getDataFim());
        BigDecimal valorTotal = diaria.multiply(BigDecimal.valueOf(dias));
        BigDecimal rendaTotal = calcularRendaCliente(cliente);

        pedido.setClienteNome(cliente.getNome());
        pedido.setModeloCarro(veiculo.getModelo() + " (" + veiculo.getPlaca() + ")");
        pedido.setValorDiaria(diaria.setScale(2, RoundingMode.HALF_UP));
        pedido.setValorTotal(valorTotal.setScale(2, RoundingMode.HALF_UP));
        pedido.setRendaMensalConsiderada(rendaTotal.setScale(2, RoundingMode.HALF_UP));
        pedido.setDataCriacao(LocalDate.now());
        pedido.setStatus(StatusPedido.PENDENTE);
        pedido.setObservacaoAnalise(gerarParecerPreliminar(valorTotal, rendaTotal));

        return pedidoRepository.save(pedido);
    }

    public PedidoAluguel aprovarPedido(String id, String agenteId, String observacao) {
        PedidoAluguel pedido = buscarPorId(id);
        if (pedido.getStatus() == StatusPedido.CANCELADO) {
            throw new IllegalArgumentException("Pedido cancelado não pode ser aprovado.");
        }

        Agente agente = buscarAgente(agenteId);

        pedido.setStatus(StatusPedido.APROVADO);
        pedido.setAgenteId(agente.getId());
        pedido.setAgenteNome(agente.getNome() + " (" + agente.getTipo() + ")");
        pedido.setDataAnalise(LocalDate.now());
        pedido.setObservacaoAnalise(
                (observacao != null && !observacao.isBlank()) ? observacao : "Aprovado pelo agente."
        );
        PedidoAluguel salvo = pedidoRepository.save(pedido);

        if (salvo.getVeiculoId() != null && !salvo.getVeiculoId().isBlank()) {
            veiculoRepository.findById(salvo.getVeiculoId()).ifPresent(veiculo -> {
                veiculo.setStatus(StatusVeiculo.ALUGADO);
                veiculoRepository.save(veiculo);
            });
        }

        contratoRepository.findByPedidoId(salvo.getId()).orElseGet(() -> {
            ContratoAluguel contrato = new ContratoAluguel();
            contrato.setPedidoId(salvo.getId());
            contrato.setClienteId(salvo.getClienteId());
            contrato.setClienteNome(salvo.getClienteNome());
            contrato.setVeiculoId(salvo.getVeiculoId());
            contrato.setModeloCarro(salvo.getModeloCarro());
            contrato.setDataInicio(salvo.getDataInicio());
            contrato.setDataFim(salvo.getDataFim());
            contrato.setDataEmissao(LocalDate.now());
            contrato.setValorTotal(salvo.getValorTotal());
            contrato.setStatus(StatusContrato.ATIVO);
            return contratoRepository.save(contrato);
        });

        return salvo;
    }

    public PedidoAluguel rejeitarPedido(String id, String agenteId, String observacao) {
        PedidoAluguel pedido = buscarPorId(id);
        if (pedido.getStatus() == StatusPedido.CANCELADO) {
            throw new IllegalArgumentException("Pedido cancelado não pode ser reprovado.");
        }

        Agente agente = buscarAgente(agenteId);

        pedido.setStatus(StatusPedido.REJEITADO);
        pedido.setAgenteId(agente.getId());
        pedido.setAgenteNome(agente.getNome() + " (" + agente.getTipo() + ")");
        pedido.setDataAnalise(LocalDate.now());
        pedido.setObservacaoAnalise(
                (observacao != null && !observacao.isBlank()) ? observacao : "Rejeitado pelo agente."
        );
        return pedidoRepository.save(pedido);
    }

    public PedidoAluguel cancelarPedido(String id) {
        PedidoAluguel pedido = buscarPorId(id);
        pedido.setStatus(StatusPedido.CANCELADO);
        pedido.setObservacaoAnalise("Cancelado pelo cliente.");
        return pedidoRepository.save(pedido);
    }

    private PedidoAluguel buscarPorId(String id) {
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Pedido de aluguel não encontrado."));
    }

    private Agente buscarAgente(String agenteId) {
        if (agenteId == null || agenteId.isBlank()) {
            throw new IllegalArgumentException("Selecione um agente responsável para realizar a avaliação.");
        }
        return agenteRepository.findById(agenteId)
                .orElseThrow(() -> new IllegalArgumentException("Agente não encontrado."));
    }

    private BigDecimal calcularRendaCliente(Cliente cliente) {
        List<RendimentoEmpregador> rendimentos = cliente.getRendimentos();
        if (rendimentos == null || rendimentos.isEmpty()) {
            return BigDecimal.ZERO;
        }

        BigDecimal total = BigDecimal.ZERO;
        for (RendimentoEmpregador item : rendimentos) {
            if (item != null && item.getValorRendimento() != null) {
                total = total.add(BigDecimal.valueOf(item.getValorRendimento()));
            }
        }
        return total;
    }

    private String gerarParecerPreliminar(BigDecimal valorTotal, BigDecimal rendaTotal) {
        if (rendaTotal.compareTo(BigDecimal.ZERO) <= 0) {
            return "Atenção: cliente sem renda mensal registrada para análise automática.";
        }
        if (valorTotal.compareTo(rendaTotal) <= 0) {
            return "Análise favorável: valor total do aluguel dentro da renda mensal informada.";
        }
        return "Análise manual recomendada: valor total do aluguel supera a renda mensal informada.";
    }
}