package esercizio9;

import java.io.Serializable;

public class Libro implements Serializable{

	
	private static final long serialVersionUID = 1L;
	
	
	private String titolo;
	private String autore;
	private transient double prezzo;
	
	
	public Libro() {}

	
	public Libro(String titolo, String autore, double prezzo) {
		super();
		this.titolo = titolo;
		this.autore = autore;
		this.prezzo = prezzo;
	}
	
	public String getTitolo() {
		return titolo;
	}
	public void setTitolo(String titolo) {
		this.titolo = titolo;
	}
	public String getAutore() {
		return autore;
	}
	public void setAutore(String autore) {
		this.autore = autore;
	}
	public double getPrezzo() {
		return prezzo;
	}
	public void setPrezzo(double prezzo) {
		this.prezzo = prezzo;
	}


	@Override
	public String toString() {
		return "Libro [titolo=" + titolo + ", autore=" + autore + ", prezzo=" + prezzo +"]";
	}
	

}
