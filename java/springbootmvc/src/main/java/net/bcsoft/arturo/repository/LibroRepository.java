package net.bcsoft.arturo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import net.bcsoft.arturo.model.Libro;
import net.bcsoft.arturo.model.Studente;

public interface LibroRepository extends JpaRepository<Libro, Integer>{

	List<Libro> findAllByIdStudente(int idStudente);
	
	Libro findByIsbn(String isbn);
}
