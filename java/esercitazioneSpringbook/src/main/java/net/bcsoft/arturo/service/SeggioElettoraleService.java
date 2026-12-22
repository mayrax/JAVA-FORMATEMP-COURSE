package net.bcsoft.arturo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import net.bcsoft.arturo.model.SeggioElettorale;
import net.bcsoft.arturo.repository.SeggioRepository;

@Service
public class SeggioElettoraleService implements InterfacciaService<SeggioElettorale>{
	
	public final SeggioRepository seggioRepository;
	

	public SeggioElettoraleService(SeggioRepository seggioRepository) {
		super();
		this.seggioRepository = seggioRepository;
	}

	@Override
	public SeggioElettorale getById(int id) {
		return seggioRepository.findById(id).orElseThrow(() -> new RuntimeException("Il seggio con id " + id + " non è stato trovato"));
	}

	@Override
	public void save(SeggioElettorale seggioElettorale) {
		seggioRepository.save(seggioElettorale);
		
	}

	@Override
	public List<SeggioElettorale> getAll() {
		return seggioRepository.findAll();
	}

	@Override
	public void deleteById(int id) {
		seggioRepository.deleteById(id);
		
	}

}
