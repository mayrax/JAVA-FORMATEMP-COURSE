package beans;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;

@ComponentScan("beans")
public class Main {

	public static void main(String[] args) {
		
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(Main.class);
		
		Motore motore = context.getBean(Motore.class);
		
		motore.setPistoni(0);
		motore.setTipologia("elettrico");
		
		
		Motore motore2 = context.getBean(Motore.class);
		
		motore.setPistoni(4);
		motore.setTipologia("benzina");
		
		Automobile auto = context.getBean(Automobile.class);
		auto.setBrand("mercedes");
		auto.setTarga("ITked32");
		auto.getMotore();
		
		System.out.println(motore);
		System.out.println("-------------------------");
		System.out.println(auto);
		
		
		context.close();

	}

}
