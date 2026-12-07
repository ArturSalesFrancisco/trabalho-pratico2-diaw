package com.locadora.sistema_aluguel_carros.controller;

import com.locadora.sistema_aluguel_carros.model.ContratoAluguel;
import com.locadora.sistema_aluguel_carros.model.StatusContrato;
import com.locadora.sistema_aluguel_carros.model.StatusVeiculo;
import com.locadora.sistema_aluguel_carros.repository.ContratoAluguelRepository;
import com.locadora.sistema_aluguel_carros.repository.VeiculoRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/contratos")
public class ContratoAluguelController {

    private final ContratoAluguelRepository contratoRepository;
    private final VeiculoRepository veiculoRepository;

    public ContratoAluguelController(ContratoAluguelRepository contratoRepository,
                                   VeiculoRepository veiculoRepository) {
        this.contratoRepository = contratoRepository;
        this.veiculoRepository = veiculoRepository;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("contratos", contratoRepository.findAll());
        return "contratos/index";
    }

    @PostMapping("/{id}/encerrar")
    public String encerrar(@PathVariable String id, RedirectAttributes redirectAttributes) {
        ContratoAluguel contrato = contratoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Contrato não encontrado."));
        contrato.setStatus(StatusContrato.ENCERRADO);
        contratoRepository.save(contrato);

        if (contrato.getVeiculoId() != null && !contrato.getVeiculoId().isBlank()) {
            veiculoRepository.findById(contrato.getVeiculoId()).ifPresent(veiculo -> {
                veiculo.setStatus(StatusVeiculo.DISPONIVEL);
                veiculoRepository.save(veiculo);
            });
        }

        redirectAttributes.addFlashAttribute("mensagemSucesso", "Contrato encerrado.");
        return "redirect:/contratos";
    }
}