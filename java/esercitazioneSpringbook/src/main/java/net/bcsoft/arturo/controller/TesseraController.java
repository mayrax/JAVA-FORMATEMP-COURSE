package net.bcsoft.arturo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import net.bcsoft.arturo.service.TesseraElettoraleService;


@Controller
public class TesseraController {
	
	private final TesseraElettoraleService tesseraElettoraleService;

	public TesseraController(TesseraElettoraleService tesseraElettoraleService) {
		super();
		this.tesseraElettoraleService = tesseraElettoraleService;
	}
	
	
	@GetMapping("/tessere")
	public String listaPersone(Model model) {
		model.addAttribute("listaTessere", tesseraElettoraleService.getAll());
		return "tessere";
	}

}