package net.bcsoft.arturo.config;

import java.time.LocalDate;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import net.bcsoft.arturo.model.Persona;
import net.bcsoft.arturo.model.SeggioElettorale;
import net.bcsoft.arturo.model.TesseraElettorale;
import net.bcsoft.arturo.repository.PersonaRepository;
import net.bcsoft.arturo.repository.SeggioRepository;
import net.bcsoft.arturo.repository.TesseraRepository;


@Configuration
public class LoadDatabase {
	
	private static final Logger log = LoggerFactory.getLogger(LoadDatabase.class);
	
	@Bean
	CommandLineRunner initDatabase(PersonaRepository personaRepository, SeggioRepository seggioRepository, TesseraRepository tesseraRepository) {
		
		return args -> {
			if (personaRepository.count() > 0) {
			    return;
			}

			
			try {
				//Persone
				Persona carmen = personaRepository.save(new Persona("Carmen", "Rossi", "RSTCR29001"));
				Persona mario = personaRepository.save(new Persona("Mario", "Bianchi", "LJTM22A851S"));
				Persona stefano = personaRepository.save(new Persona("Stefano", "Lavori", "SLC378F25A"));
				log.info("caricate le persone");
 
				//Seggi
				SeggioElettorale roma = seggioRepository.save(new SeggioElettorale("0001", "Roma", "Via manzoni 12", "Lazio"));
				SeggioElettorale milano = seggioRepository.save(new SeggioElettorale("0002", "Milano", "Via dante 12", "Lombardia"));
				log.info("caricati i seggi");
 
				//Tessere (per ultime perché usano persone e seggi già salvati)
				tesseraRepository.save(new TesseraElettorale("01", LocalDate.of(2030, 12, 31), carmen, roma));
				tesseraRepository.save(new TesseraElettorale("02", LocalDate.of(2031, 6, 30), mario, roma));
				tesseraRepository.save(new TesseraElettorale("03", LocalDate.of(2032, 3, 15), stefano, milano));
				log.info("caricate le tessere");
				
			}catch(Exception e) {
				e.printStackTrace();
				log.error("problemi con caricamento");
				log.info("caricamento non riuscito" + e.getClass().getSimpleName());
			}
			
			log.info("persone: " + personaRepository.count());
			log.info("seggi: " + seggioRepository.count());
			log.info("tessere: " + tesseraRepository.count());
			
			
			};
			
			
		}
	
}
