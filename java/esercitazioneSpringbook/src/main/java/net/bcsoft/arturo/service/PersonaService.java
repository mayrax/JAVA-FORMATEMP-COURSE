package net.bcsoft.arturo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import net.bcsoft.arturo.model.Persona;
import net.bcsoft.arturo.repository.PersonaRepository;

@Service

public class PersonaService implements InterfacciaService<Persona>{
	
	public final PersonaRepository personaRepository;

	public PersonaService(PersonaRepository personaRepository) {
		super();
		this.personaRepository = personaRepository;
	}

	@Override
	public Persona getById(int id) {
		return personaRepository.findById(id).orElseThrow(() -> new RuntimeException("la persona con id " + id + " non è stata trovata"));
	}

	@Override
	public void save(Persona persona) {
		personaRepository.save(persona);
		
	}

	@Override
	public List<Persona> getAll() {
		return personaRepository.findAll();
	}

	@Override
	public void deleteById(int id) {
		personaRepository.deleteById(id);
		
	}

}
