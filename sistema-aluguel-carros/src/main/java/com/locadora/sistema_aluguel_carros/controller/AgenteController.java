package com.locadora.sistema_aluguel_carros.controller;

import com.locadora.sistema_aluguel_carros.model.Agente;
import com.locadora.sistema_aluguel_carros.model.TipoAgente;
import com.locadora.sistema_aluguel_carros.repository.AgenteRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/agentes")
public class AgenteController {

    private final AgenteRepository agenteRepository;

    public AgenteController(AgenteRepository agenteRepository) {
        this.agenteRepository = agenteRepository;
    }

    private void popularModel(Model model) {
        model.addAttribute("agentes", agenteRepository.findAll());
        model.addAttribute("tiposAgente", TipoAgente.values());
    }

    @GetMapping
    public String listar(Model model) {
        popularModel(model);
        model.addAttribute("agenteForm", new Agente());
        model.addAttribute("editando", false);
        return "agentes/index";
    }

    @GetMapping("/{id}/editar")
    public String editarForm(@PathVariable String id, Model model, RedirectAttributes redirectAttributes) {
        return agenteRepository.findById(id)
                .map(agente -> {
                    popularModel(model);
                    model.addAttribute("agenteForm", agente);
                    model.addAttribute("editando", true);
                    return "agentes/index";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("mensagemErro", "Agente não encontrado.");
                    return "redirect:/agentes";
                });
    }

    @PostMapping
    public String salvar(@ModelAttribute("agenteForm") Agente agente,
                     RedirectAttributes redirectAttributes) {
    if (agente.getId() != null && agente.getId().isBlank()) {
        agente.setId(null);
    }
    if (agente.getTipo() == null) {
        agente.setTipo(TipoAgente.EMPRESA);
    }
    boolean editando = agente.getId() != null;
    agenteRepository.save(agente);
    redirectAttributes.addFlashAttribute(
            "mensagemSucesso",
            editando ? "Agente atualizado com sucesso!" : "Agente cadastrado com sucesso!"
    );
    return "redirect:/agentes";
}

    @PostMapping("/{id}/excluir")
    public String excluir(@PathVariable String id, RedirectAttributes redirectAttributes) {
        if (!agenteRepository.existsById(id)) {
            redirectAttributes.addFlashAttribute("mensagemErro", "Agente não encontrado.");
            return "redirect:/agentes";
        }
        agenteRepository.deleteById(id);
        redirectAttributes.addFlashAttribute("mensagemSucesso", "Agente excluído com sucesso!");
        return "redirect:/agentes";
    }
}