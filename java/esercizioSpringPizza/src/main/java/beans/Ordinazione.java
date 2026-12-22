package beans;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import jakarta.annotation.Resource;

public class Ordinazione {

	private int tavolo;

	//iniettata da Spring sul setter
	private Pizza pizza;

	public Ordinazione() {
		super();
	}

	public Ordinazione(int cliente) {
		super();
		this.tavolo = cliente;
	}

	public int getCliente() {
		return tavolo;
	}

	public void setCliente(int cliente) {
		this.tavolo = cliente;
	}

	public Pizza getPizza() {
		return pizza;
	}

	//@Resource(name = "pizzaRossa") sostituisce @Autowired + @Qualifier
	@Resource(name = "pizzaRossa")
	public void setPizza(Pizza pizza) {
		this.pizza = pizza;
	}

	public String riepilogo() {
		return "Ordinazione del tavolo " + this.tavolo + ": " + this.pizza.descrivi();
	}

	@PostConstruct
	public void metodoPostConstruct() {
		System.out.println("Bean Ordinazione appena creato, pizza iniettata: " + this.pizza.getTipo());
	}

	@PreDestroy
	public void metodoPreDestroy() {
		System.out.println("Bean Ordinazione del tavolo " + this.tavolo + " sta per essere rimosso da Spring");
	}

	@Override
	public String toString() {
		return "Ordinazione [tavolo=" + tavolo + ", pizza=" + pizza + "]";
	}

}