package net.bcsoft.primoProgettoSpringBoot.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.ui.Model;


@RequestMapping("params")
@Controller
public class ControllerJava {
	
	//http://localhost:8081/params?testo=ciao
	//model.addAttribute("nome", valore) -> la view leggerà ${nome}
	@RequestMapping(params = "testo")
	public String visualizzaTesto(@RequestParam("testo") String testo, Model model) {
		model.addAttribute("testo", testo);
		return "index"; //-> templates/index.html
	}
	

	//http://localhost:8081/params?prodotto=scarpe
	@RequestMapping(params = "prodotto")
	public String visualizzaProdotto(@RequestParam("prodotto") String prodotto, Model model) {
		model.addAttribute("testo", "Prodotto venduto: " + prodotto);
		return "index";
	}
	
	//http://localhost:8081/params?quantita=12
	//Spring converte da solo la stringa dell'url in numero
	@RequestMapping(params = "quantita")
	public String visualizzaQuantita(@RequestParam("quantita") int quantita, Model model) {
		model.addAttribute("testo", "Quantità venduta: " + quantita);
		return "index";
	}

	//http://localhost:8081/params?descrizione=scarpe da corsa&prezzo=79.90
	//params = {...} scatta solo se sono presenti entrambi i parametri
	@RequestMapping(params = {"descrizione", "prezzo"})
	public String visualizzaDescrizionePrezzo(@RequestParam("descrizione") String descrizione,
			@RequestParam("prezzo") double prezzo, Model model) {
		model.addAttribute("testo", descrizione + " costa " + prezzo + " euro");
		return "index";
	}

	//http://localhost:8081/params/Mario/vendita?prodotto=abiti
	//parametro dopo il "?", letto da @RequestParam come anche {cliente}
	@RequestMapping("{cliente}/vendita")
	public String visualizzaVendita(@PathVariable String cliente,
			@RequestParam String prodotto, Model model) {
		model.addAttribute("testo", "Il cliente " + cliente + " ha acquistato " + prodotto);
		return "index";
	}
		
}
