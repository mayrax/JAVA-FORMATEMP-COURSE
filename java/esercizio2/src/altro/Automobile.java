package altro;

public class Automobile {
	
	String targa;
	String marca;
	int chilometraggio;
	
	// Costruttore vuoto
	public Automobile() {
	
	}
	
	// Costruttore parametrizzato
	public Automobile(String targa, String marca, int chilometraggio) {
		this.targa = targa;
		this.marca = marca;
		this.chilometraggio = chilometraggio;
	}

}
