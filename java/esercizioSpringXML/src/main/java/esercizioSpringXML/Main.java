package esercizioSpringXML;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import beans.Automobile;
import beans.Motore;

public class Main {

	public static void main(String[] args) {
		
		// java
		Motore motore = new Motore(4, "diesel");
		
		Automobile auto = new Automobile("4691hjwe","toyota", motore);
		
		System.out.println(auto);
		
		// spring
		
		ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("configurazione.xml");
		
		Motore motoreSpring = context.getBean("beanMotore", Motore.class);
		System.out.println(motoreSpring);
		
		
		Automobile autoSpring = context.getBean("beanAutomobile", Automobile.class);
		System.out.println(autoSpring);
		

	}

}
