package com.locadora.sistema_aluguel_carros.controller;

import com.locadora.sistema_aluguel_carros.model.Cliente;
import com.locadora.sistema_aluguel_carros.model.RendimentoEmpregador;
import com.locadora.sistema_aluguel_carros.service.ClienteService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    private void garantirTresSlotsRendimento(Cliente cliente) {
        while (cliente.getRendimentos().size() < 3) {
            cliente.getRendimentos().add(new RendimentoEmpregador("", null));
        }
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("clientes", clienteService.listarTodos());
        return "clientes/index";
    }

    @GetMapping("/novo")
    public String novoForm(Model model) {
        Cliente cliente = new Cliente();
        garantirTresSlotsRendimento(cliente);
        model.addAttribute("cliente", cliente);
        return "clientes/form";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Cliente cliente, Model model) {
        try {
            clienteService.salvar(cliente);
            return "redirect:/clientes";
        } catch (Exception e) {
            garantirTresSlotsRendimento(cliente);
            model.addAttribute("cliente", cliente);
            model.addAttribute("erro", e.getMessage());
            return "clientes/form";
        }
    }

    @GetMapping("/{id}/editar")
    public String editarForm(@PathVariable String id, Model model) {
        Cliente cliente = clienteService.buscarPorId(id);
        if (cliente == null) {
            return "redirect:/clientes";
        }
        garantirTresSlotsRendimento(cliente);
        model.addAttribute("cliente", cliente);
        return "clientes/form";
    }

    @PostMapping("/{id}/excluir")
    public String excluir(@PathVariable String id) {
        clienteService.excluir(id);
        return "redirect:/clientes";
    }
}