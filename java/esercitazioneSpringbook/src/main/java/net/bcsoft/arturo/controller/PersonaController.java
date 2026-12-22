package net.bcsoft.arturo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import net.bcsoft.arturo.model.Persona;
import net.bcsoft.arturo.service.PersonaService;

@Controller
public class PersonaController {
	
	private final PersonaService personaService;

	public PersonaController(PersonaService personaService) {
		super();
		this.personaService = personaService;
	}
	
	
	@GetMapping("/persone")
	public String listaPersone(Model model) {
		model.addAttribute("listaPersone", personaService.getAll());
		return "persone";
	}
	
	@GetMapping("/eliminaPersona/{id}")
    public String eliminaPersona(@PathVariable("id") int id) {
        personaService.deleteById(id);
        return "redirect:/persone";
    }
	
	// crea una nuova persona ma non la trascrive nel db
    @GetMapping("/nuovaPersona")
    public String nuovaPersona(Model model) {
        model.addAttribute("persona", new Persona());
        return "personeForm";
    }
    
    // così la andiamo a salvare nel db
    @PostMapping("/salvaPersona")
    public String salvaPersona(@ModelAttribute("persona") Persona persona) {
        try {
            personaService.save(persona);
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("si è verificato un errore con il salvataggio della persona");
            return "personeForm";
        }
        return "redirect:/persone";
    }
    
    @GetMapping("/modificaPersona/{id}")
    public String modificaPersona(@PathVariable("id") int id, Model model) {
        model.addAttribute("persona", personaService.getById(id));
        return "personeForm";
    }

}
