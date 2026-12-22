package net.bcsoft.arturo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import net.bcsoft.arturo.service.ClienteServiceImpl;

@Controller
public class ClienteController {

    private final ClienteServiceImpl clienteService;

    public ClienteController(ClienteServiceImpl clienteService) {
        this.clienteService = clienteService;
    }

    @GetMapping("/clienti")
    public String listaClienti(Model model) {
        model.addAttribute("listaClienti", clienteService.getAll());
        return "clienti";
    }

    @GetMapping("/eliminaCliente/{id}")
    public String eliminaCliente(@PathVariable("id") int id) {
        clienteService.deleteById(id);
        return "redirect:/clienti";
    }
}