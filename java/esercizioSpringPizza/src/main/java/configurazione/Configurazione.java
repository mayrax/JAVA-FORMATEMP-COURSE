package configurazione;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;


import beans.Ordinazione;

@Configuration
// importazione della classe così nel main andiamo a chiamare solo questa configurazione
@Import(PizzaConfig.class)
public class Configurazione {
	
	
	@Bean
	public Ordinazione ordinazione() {
		return new Ordinazione(1);
	}

}
