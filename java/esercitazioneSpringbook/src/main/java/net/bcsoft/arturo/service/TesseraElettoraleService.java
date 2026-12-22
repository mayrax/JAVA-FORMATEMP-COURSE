package net.bcsoft.arturo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import net.bcsoft.arturo.model.TesseraElettorale;
import net.bcsoft.arturo.repository.TesseraRepository;

@Service
public class TesseraElettoraleService implements InterfacciaService<TesseraElettorale>{
	
	public final TesseraRepository tesseraRepository;
	

	public TesseraElettoraleService(TesseraRepository tesseraRepository) {
		super();
		this.tesseraRepository = tesseraRepository;
	}

	@Override
	public TesseraElettorale getById(int id) {
		return tesseraRepository.findById(id).orElseThrow(() -> new RuntimeException("la tessera con id " + id + " non è stata trovata"));
	}

	@Override
	public void save(TesseraElettorale tesseraElettorale) {
		tesseraRepository.save(tesseraElettorale);
		
	}

	@Override
	public List<TesseraElettorale> getAll() {
		
		return tesseraRepository.findAll();
	}

	@Override
	public void deleteById(int id) {
		tesseraRepository.deleteById(id);
		
	}

}
