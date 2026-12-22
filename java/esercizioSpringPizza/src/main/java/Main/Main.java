package Main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import beans.Ordinazione;
import beans.Pizza;
import configurazione.Configurazione;

public class Main {
	public static void main(String[] args) {
		
		// importazione di un singolo file di configurazione che importa a sua volta pizzaConfig
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(Configurazione.class);
		
		System.out.println("--------------");
		
		Pizza rossa = context.getBean("pizzaRossa", Pizza.class);
		Pizza bianca = context.getBean("pizzaBianca", Pizza.class); // dicitura Lazy viene creato ora l'oggetto
		
		System.out.println("--------------");
		
		System.out.println(rossa.descrivi());
		System.out.println(bianca.descrivi()); 
		
		System.out.println("--------------");
		
		
		Ordinazione ordinazione = context.getBean(Ordinazione.class); // senza Lazy creato all'inizio
		
		System.out.println("--------------");
		
		System.out.println(ordinazione.riepilogo());
		
		System.out.println("--------------");
		
		context.close();
	}

}
