package altro;

public class Appartamento {
	int metratura;
	int numeroLocali;
	String locazione;
	
	
	// Costruttore vuoto
    public Appartamento() {

    }

    // Costruttore parametrizzato
    public Appartamento(int metratura, int numeroLocali, String locazione) {
        this.metratura = metratura;
        this.numeroLocali = numeroLocali;
        this.locazione = locazione;
    }
}
