package net.bcsoft.arturo.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import net.bcsoft.arturo.model.Libro;
import net.bcsoft.arturo.model.Matricola;
import net.bcsoft.arturo.model.Studente;
import net.bcsoft.arturo.repository.LibroRepository;
import net.bcsoft.arturo.repository.MatricolaRepository;
import net.bcsoft.arturo.repository.StudenteRepository;

// @Configuration indica che la classe contiene le configurazioni
// dell'applicazione e i bean, contiene le informazioni
// degli oggetti da creare e gestire

@Configuration
public class LoadDatabase {
	
	// registra le informazioni sulle operazioni eseguite
	private static final Logger log = LoggerFactory.getLogger(LoadDatabase.class);
	
	
	@Bean
	CommandLineRunner initDatabase(StudenteRepository studenteRepository, MatricolaRepository matricolaRepository, LibroRepository libroRepository) {
		
		return args -> {
			
			try {
				
				//log.info("Caricamento dati" + studenteRepository.save(new Studente("carmen", "Blu", "carmen@gmail.com", new Matricola("mat001"))));
				//log.info("Caricamento dati" + studenteRepository.save(new Studente("diego", "verde", "diego@gmail.com", new Matricola("mat002"))));
				//log.info("Caricamento dati" + studenteRepository.save(new Studente("luigi", "Rosso", "luigi@gmail.com", new Matricola("mat003"))));
				
				log.info("Caricamento dati" + libroRepository.save(new Libro("i promessi sposi", "manzoni", "romanzo storico", "abcde", 1)));
				log.info("Caricamento dati" + libroRepository.save(new Libro("il signore degli anelli", "tolkien", "romanzo fantasy", "bcdef", 2)));
				log.info("Caricamento dati" + libroRepository.save(new Libro("harry potter", "rowling", "romanzo fantasy", "cdefg", 3)));
				
				
			}catch(Exception e) {
				e.printStackTrace();
				log.error("Problemi con caricamento");
				log.info("Caricamento non riuscito" + e.getClass().getSimpleName());
				
			}
			
			log.info("trovo tutti gli studenti con cognome verde" + studenteRepository.findAllByCognome("verde"));
			
			log.info("trovo tutti i libri con specifico isbn" + libroRepository.findByIsbn("bcdef"));
			
		};
		
	}
	

}
