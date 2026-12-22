package net.bcsoft.arturo.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import net.bcsoft.arturo.model.Cliente;
import net.bcsoft.arturo.model.Ordine;
import net.bcsoft.arturo.repository.ClienteRepository;
import net.bcsoft.arturo.repository.OrdineRepository;


@Configuration
public class LoadDb {
	
	private static final Logger log = LoggerFactory.getLogger(LoadDb.class);
	
	@Bean
	CommandLineRunner initDatabase(ClienteRepository clienteRepository, OrdineRepository ordineRepository) {
		
		return args -> {
			
			
			try {
				//Cliente carmen = clienteRepository.save(new Cliente("carmen", "rossi"));
				//log.info("Caricamento dati: " + carmen);

				//Cliente mario = clienteRepository.save(new Cliente("mario", "rossi"));
				//log.info("Caricamento dati: " + mario);

				//Cliente stefano = clienteRepository.save(new Cliente("stefano", "lavori"));
				//log.info("Caricamento dati: " + stefano);
				
				
				
				//log.info("Caricamento dati" + ordineRepository.save(new Ordine("primo", "pasta carbonara", carmen)));
				//log.info("Caricamento dati" + ordineRepository.save(new Ordine("secondo", "carne e patate", mario)));
				//log.info("Caricamento dati" + ordineRepository.save(new Ordine("primo", "pizza", stefano)));
				//log.info("Caricamento dati" + ordineRepository.save(new Ordine("dolce", "tiramisù", mario)));
				
			}catch(Exception e) {
				e.printStackTrace();
				log.error("Problemi con caricamento");
				log.info("Caricamento non riuscito" + e.getClass().getSimpleName());
			}
			
			//log.info("trovo tutti i clienti" + clienteRepository.findAll());
			
			
			};
			
			
		}
	
}
