package net.bcsoft.arturo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import net.bcsoft.arturo.model.Ordine;
import net.bcsoft.arturo.repository.OrdineRepository;

@Service
public class OrdineServiceImpl implements InterfacciaService<Ordine> {

    private final OrdineRepository ordineRepository;
    

    public OrdineServiceImpl(OrdineRepository ordineRepository) {
        this.ordineRepository = ordineRepository;
    }

    @Override
    public Ordine getById(int id) {
        return ordineRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("l'ordine con id " + id + " non è stato trovato"));
    }

    @Override
    public void save(Ordine ordine) {
    	ordineRepository.save(ordine);
    }

    @Override
    public List<Ordine> getAll() {
        return ordineRepository.findAll();
    }

    @Override
    public void deleteById(int id) {
    	ordineRepository.deleteById(id);
    }
}