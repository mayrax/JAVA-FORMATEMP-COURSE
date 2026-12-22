package altro;

public class Telecomando {
	String marca; 
	String modello; 
	int numeroPulsanti;
	
	
	
	// costruttore vuoto
		public Telecomando() {
			
		}
		
		// costruttore parametrizzato
		public Telecomando(String marca, String modello, int numeroPulsanti) {
			this.marca = marca;
			this.modello = modello;
			this.numeroPulsanti = numeroPulsanti;
		}

}
