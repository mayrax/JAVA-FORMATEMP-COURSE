package net.bcsoft.arturo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import net.bcsoft.arturo.model.Cliente;
import net.bcsoft.arturo.repository.ClienteRepository;

@Service
public class ClienteServiceImpl implements InterfacciaService<Cliente> {

    private final ClienteRepository clienteRepository;
    

    public ClienteServiceImpl(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    @Override
    public Cliente getById(int id) {
        return clienteRepository.findById(id).orElseThrow(() -> new RuntimeException("Il cliente con id " + id + " non è stato trovato"));
    }

    @Override
    public void save(Cliente cliente) {
        clienteRepository.save(cliente);
    }

    @Override
    public List<Cliente> getAll() {
        return clienteRepository.findAll();
    }

    @Override
    public void deleteById(int id) {
        clienteRepository.deleteById(id);
    }
}