package configurazione;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;

import beans.Pizza;

@Configuration
public class PizzaConfig {
	
	@Lazy
	@Bean(name = "pizzaRossa")
	public Pizza pizzaRossa() {
		return new Pizza("rossa","salame piccante", 7.50);
	}
	
	@Lazy
	@Bean(name = "pizzaBianca")
	public Pizza pizzaBianca() {
		return new Pizza("bianca","mortadella e patate", 9.50);
	}

}
