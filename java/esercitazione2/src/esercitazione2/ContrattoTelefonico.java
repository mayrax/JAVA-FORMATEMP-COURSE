package esercitazione2;

public class ContrattoTelefonico {
	private long numero;
	private String nome;
	private int secondiChiamata;
	private static double COSTO_AL_SECONDO = 0.02;
	private double bolletta;
	private int chiamata;
	private int risposta;
	
	ContrattoTelefonico(){
		
	}
	
	ContrattoTelefonico(long numero, String nome){
		this.numero = numero;
		this.nome = nome;
	}
	
	public long getNumero() {
		return numero;
	}
	public void setNumero(long numero) {
		this.numero = numero;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public int getSecondiChiamata() {
		return secondiChiamata;
	}
	public void setSecondiChiamata(int secondiChiamata) {
		this.secondiChiamata = secondiChiamata;
	}
	public double getBolletta() {
		return bolletta;
	}
	public void setBolletta(double bolletta) {
		this.bolletta = bolletta;
	}
	
	public int getChiamata() {
		return chiamata;
	}

	public void setChiamata(int chiamata) {
		this.chiamata = chiamata;
	}

	public int getRisposta() {
		return risposta;
	}

	public void setRisposta(int risposta) {
		this.risposta = risposta;
	}
	
	public void chiamata(long numero, int secondiChiamata) {
		System.out.println("sto eseguendo una chiamata");
		this.chiamata ++;
		this.secondiChiamata = secondiChiamata;
	}
	
	public void risposta() {
		System.out.println("sto rispondendo a una chiamata");
		this.risposta ++;
	}
	
	
	public double costoChiamata() {
		bolletta = this.secondiChiamata * COSTO_AL_SECONDO;
		return bolletta;
	}


}
