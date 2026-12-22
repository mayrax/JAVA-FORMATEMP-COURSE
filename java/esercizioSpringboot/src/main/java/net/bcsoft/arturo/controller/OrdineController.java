package net.bcsoft.arturo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import net.bcsoft.arturo.service.OrdineServiceImpl;

@Controller
public class OrdineController {

    private final OrdineServiceImpl ordineService;

    public OrdineController(OrdineServiceImpl ordineService) {
        this.ordineService = ordineService;
    }

    @GetMapping("/ordini")
    public String listaOrdini(Model model) {
        model.addAttribute("listaOrdini", ordineService.getAll());
        return "ordini";
    }
}