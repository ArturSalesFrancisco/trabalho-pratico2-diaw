package com.locadora.sistema_aluguel_carros.controller;

import com.locadora.sistema_aluguel_carros.model.StatusVeiculo;
import com.locadora.sistema_aluguel_carros.model.TipoProprietario;
import com.locadora.sistema_aluguel_carros.model.Veiculo;
import com.locadora.sistema_aluguel_carros.repository.VeiculoRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/veiculos")
public class VeiculoController {

    private final VeiculoRepository veiculoRepository;

    public VeiculoController(VeiculoRepository veiculoRepository) {
        this.veiculoRepository = veiculoRepository;
    }

    private void popularModelComuns(Model model) {
        model.addAttribute("veiculos", veiculoRepository.findAll());
        model.addAttribute("tiposProprietario", TipoProprietario.values());
        model.addAttribute("statusDisponiveis", StatusVeiculo.values());
    }

    @GetMapping
    public String listar(Model model) {
        popularModelComuns(model);
        model.addAttribute("veiculoForm", new Veiculo());
        model.addAttribute("editando", false);
        return "veiculos/index";
    }

    @GetMapping("/{id}/editar")
    public String editarForm(@PathVariable String id, Model model, RedirectAttributes redirectAttributes) {
        return veiculoRepository.findById(id)
                .map(veiculo -> {
                    popularModelComuns(model);
                    model.addAttribute("veiculoForm", veiculo);
                    model.addAttribute("editando", true);
                    return "veiculos/index";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("mensagemErro", "Veículo não encontrado.");
                    return "redirect:/veiculos";
                });
    }

    @PostMapping
    public String salvar(@ModelAttribute("veiculoForm") Veiculo veiculo,
                         RedirectAttributes redirectAttributes) {
        if (veiculo.getStatus() == null) {
            veiculo.setStatus(StatusVeiculo.DISPONIVEL);
        }
        if (veiculo.getProprietarioTipo() == null) {
            veiculo.setProprietarioTipo(TipoProprietario.EMPRESA);
        }
        boolean isEdicao = veiculo.getId() != null && !veiculo.getId().isBlank();
        veiculoRepository.save(veiculo);
        redirectAttributes.addFlashAttribute(
                "mensagemSucesso",
                isEdicao ? "Veículo atualizado com sucesso!" : "Veículo cadastrado com sucesso!"
        );
        return "redirect:/veiculos";
    }

    @PostMapping("/{id}/excluir")
    public String excluir(@PathVariable String id, RedirectAttributes redirectAttributes) {
        if (!veiculoRepository.existsById(id)) {
            redirectAttributes.addFlashAttribute("mensagemErro", "Veículo não encontrado.");
            return "redirect:/veiculos";
        }
        veiculoRepository.deleteById(id);
        redirectAttributes.addFlashAttribute("mensagemSucesso", "Veículo excluído com sucesso!");
        return "redirect:/veiculos";
    }
}