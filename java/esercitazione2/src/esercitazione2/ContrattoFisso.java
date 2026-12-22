package esercitazione2;

public class ContrattoFisso extends ContrattoTelefonico{
	
	private String indirizzoUtenza;
	
	
	ContrattoFisso(){}
	
	ContrattoFisso(long numero, String nome, String indirizzoUtenza){
		super(numero,nome);
		this.setIndirizzoUtenza(indirizzoUtenza);
	}

	public String getIndirizzoUtenza() {
		return indirizzoUtenza;
	}

	public void setIndirizzoUtenza(String indirizzoUtenza) {
		this.indirizzoUtenza = indirizzoUtenza;
	}

}
