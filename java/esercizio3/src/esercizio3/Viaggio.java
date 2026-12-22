package esercizio3;

public class Viaggio {
	String nomeLocalita;
	int durataGiorni;
	double costo;

	// Costruttore vuoto
	public Viaggio() {

	}

	// Costruttore parametrizzato
	public Viaggio(String nomeLocalita, int durataGiorni, double costo) {
		this.nomeLocalita = nomeLocalita;
		this.durataGiorni = durataGiorni;
		this.costo = costo;
	}

	// Stampa le informazioni sul viaggio
	public void stampaInfo() {
		System.out.println("Viaggio a " + nomeLocalita + ", durata " + durataGiorni + " giorni, costo " + costo + " euro");
	}
	
	
	public double costoGiornaliero() {
		return costo / durataGiorni;
	}

	// Applica uno sconto in percentuale al costo
	public void giorniSenzaTragitto(int giorniTragitto) {
		System.out.println(durataGiorni - giorniTragitto);
	}

}
