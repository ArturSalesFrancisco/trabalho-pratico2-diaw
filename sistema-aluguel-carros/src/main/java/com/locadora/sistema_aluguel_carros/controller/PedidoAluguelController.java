package com.locadora.sistema_aluguel_carros.controller;

import com.locadora.sistema_aluguel_carros.model.PedidoAluguel;
import com.locadora.sistema_aluguel_carros.model.StatusVeiculo;
import com.locadora.sistema_aluguel_carros.repository.AgenteRepository;
import com.locadora.sistema_aluguel_carros.repository.ClienteRepository;
import com.locadora.sistema_aluguel_carros.repository.VeiculoRepository;
import com.locadora.sistema_aluguel_carros.service.PedidoAluguelService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/pedidos")
public class PedidoAluguelController {

    private final PedidoAluguelService pedidoService;
    private final ClienteRepository clienteRepository;
    private final VeiculoRepository veiculoRepository;
    private final AgenteRepository agenteRepository;

    public PedidoAluguelController(PedidoAluguelService pedidoService,
                                   ClienteRepository clienteRepository,
                                   VeiculoRepository veiculoRepository,
                                   AgenteRepository agenteRepository) {
        this.pedidoService = pedidoService;
        this.clienteRepository = clienteRepository;
        this.veiculoRepository = veiculoRepository;
        this.agenteRepository = agenteRepository;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("pedidos", pedidoService.listarTodos());
        model.addAttribute("clientes", clienteRepository.findAll());
        model.addAttribute("veiculosDisponiveis", veiculoRepository.findByStatus(StatusVeiculo.DISPONIVEL));
        model.addAttribute("agentes", agenteRepository.findAll());
        model.addAttribute("novoPedido", new PedidoAluguel());
        return "pedidos/index";
    }

    @PostMapping
    public String criar(@ModelAttribute("novoPedido") PedidoAluguel pedido,
                        RedirectAttributes redirectAttributes) {
        try {
            pedidoService.criarPedido(pedido);
            redirectAttributes.addFlashAttribute("mensagemSucesso", "Pedido de aluguel criado com sucesso!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensagemErro", e.getMessage());
        }
        return "redirect:/pedidos";
    }

    @PostMapping("/{id}/aprovar")
    public String aprovar(@PathVariable String id,
                          @RequestParam(name = "agenteId", required = false) String agenteId,
                          @RequestParam(name = "observacao", required = false) String observacao,
                          RedirectAttributes redirectAttributes) {
        try {
            pedidoService.aprovarPedido(id, agenteId, observacao);
            redirectAttributes.addFlashAttribute("mensagemSucesso", "Pedido aprovado.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensagemErro", e.getMessage());
        }
        return "redirect:/pedidos";
    }

    @PostMapping("/{id}/rejeitar")
    public String rejeitar(@PathVariable String id,
                           @RequestParam(name = "agenteId", required = false) String agenteId,
                           @RequestParam(name = "observacao", required = false) String observacao,
                           RedirectAttributes redirectAttributes) {
        try {
            pedidoService.rejeitarPedido(id, agenteId, observacao);
            redirectAttributes.addFlashAttribute("mensagemSucesso", "Pedido rejeitado.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensagemErro", e.getMessage());
        }
        return "redirect:/pedidos";
    }

    @PostMapping("/{id}/cancelar")
    public String cancelar(@PathVariable String id,
                           RedirectAttributes redirectAttributes) {
        try {
            pedidoService.cancelarPedido(id);
            redirectAttributes.addFlashAttribute("mensagemSucesso", "Pedido cancelado.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensagemErro", e.getMessage());
        }
        return "redirect:/pedidos";
    }
}