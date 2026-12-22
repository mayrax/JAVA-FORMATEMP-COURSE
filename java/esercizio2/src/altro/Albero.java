package altro;

public class Albero {
	
	String specie;
    double altezza;
    int etaAnni;

    // Costruttore vuoto
    public Albero() {

    }

    // Costruttore parametrizzato
    public Albero(String specie, double altezza, int etaAnni) {
        this.specie = specie;
        this.altezza = altezza;
        this.etaAnni = etaAnni;
    }

}
