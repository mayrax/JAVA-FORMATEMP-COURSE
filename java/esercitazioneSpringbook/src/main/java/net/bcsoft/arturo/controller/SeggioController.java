package net.bcsoft.arturo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import net.bcsoft.arturo.service.SeggioElettoraleService;



@Controller
public class SeggioController {
	
	private final SeggioElettoraleService seggioService;

	public SeggioController(SeggioElettoraleService seggioService) {
		super();
		this.seggioService = seggioService;
	}
	
	
	@GetMapping("/seggi")
	public String listaPersone(Model model) {
		model.addAttribute("listaSeggi", seggioService.getAll());
		return "seggi";
	}

}
