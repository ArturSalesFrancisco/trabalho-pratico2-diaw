package com.locadora.sistema_aluguel_carros.controller;

import com.locadora.sistema_aluguel_carros.model.ContratoCredito;
import com.locadora.sistema_aluguel_carros.model.SituacaoCredito;
import com.locadora.sistema_aluguel_carros.model.TipoAgente;
import com.locadora.sistema_aluguel_carros.repository.AgenteRepository;
import com.locadora.sistema_aluguel_carros.repository.PedidoAluguelRepository;
import com.locadora.sistema_aluguel_carros.service.ContratoCreditoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/creditos")
public class ContratoCreditoController {

    private final ContratoCreditoService creditoService;
    private final PedidoAluguelRepository pedidoRepository;
    private final AgenteRepository agenteRepository;

    public ContratoCreditoController(ContratoCreditoService creditoService,
                                     PedidoAluguelRepository pedidoRepository,
                                     AgenteRepository agenteRepository) {
        this.creditoService = creditoService;
        this.pedidoRepository = pedidoRepository;
        this.agenteRepository = agenteRepository;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("creditos", creditoService.listarTodos());
        model.addAttribute("pedidos", pedidoRepository.findAll());
        model.addAttribute("bancos", agenteRepository.findAll().stream()
                .filter(a -> a.getTipo() == TipoAgente.BANCO)
                .toList());
        model.addAttribute("todosAgentes", agenteRepository.findAll());
        model.addAttribute("situacoes", SituacaoCredito.values());
        model.addAttribute("novoCredito", new ContratoCredito());
        return "creditos/index";
    }

    @PostMapping
    public String criar(@ModelAttribute("novoCredito") ContratoCredito credito,
                        RedirectAttributes redirectAttributes) {
        try {
            creditoService.criar(credito);
            redirectAttributes.addFlashAttribute("mensagemSucesso", "Contrato de crédito registrado com sucesso!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensagemErro", e.getMessage());
        }
        return "redirect:/creditos";
    }

    @PostMapping("/{id}/situacao")
    public String atualizarSituacao(@PathVariable String id,
                                    @RequestParam SituacaoCredito situacao,
                                    RedirectAttributes redirectAttributes) {
        try {
            creditoService.atualizarSituacao(id, situacao);
            redirectAttributes.addFlashAttribute("mensagemSucesso", "Situação do crédito atualizada.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensagemErro", e.getMessage());
        }
        return "redirect:/creditos";
    }

    @PostMapping("/{id}/excluir")
    public String excluir(@PathVariable String id, RedirectAttributes redirectAttributes) {
        try {
            creditoService.excluir(id);
            redirectAttributes.addFlashAttribute("mensagemSucesso", "Contrato de crédito excluído.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensagemErro", e.getMessage());
        }
        return "redirect:/creditos";
    }
}