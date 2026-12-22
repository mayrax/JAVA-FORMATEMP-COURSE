package beans;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;


public class Pizza {

	private String tipo;        
	private String ingredienti;
	private double prezzo;

	public Pizza() {
		super();
	}

	public Pizza(String tipo, String ingredienti, double prezzo) {
		super();
		this.tipo = tipo;
		this.ingredienti = ingredienti;
		this.prezzo = prezzo;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public String getIngredienti() {
		return ingredienti;
	}

	public void setIngredienti(String ingredienti) {
		this.ingredienti = ingredienti;
	}

	public double getPrezzo() {
		return prezzo;
	}

	public void setPrezzo(double prezzo) {
		this.prezzo = prezzo;
	}

	public String descrivi() {
		return "Pizza " + this.tipo + " con " + this.ingredienti + " (" + this.prezzo + " euro)";
	}

	//invocato dopo la creazione del bean
	@PostConstruct
	public void metodoPostConstruct() {
		System.out.println("Bean Pizza " + this.tipo + " appena creato");
	}

	//invocato prima che Spring rimuova il bean
	@PreDestroy
	public void metodoPreDestroy() {
		System.out.println("Bean Pizza " + this.tipo + " sta per essere rimosso da Spring");
	}

	@Override
	public String toString() {
		return "Pizza [tipo=" + tipo + ", ingredienti=" + ingredienti + ", prezzo=" + prezzo + "]";
	}

}