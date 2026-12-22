package esercitazione2;

public class Macchinetta {
	
	private static final int CAPIENZA_CASSETTO = 5;
	
	private String marcaMacchinetta;
	private int totCaffe;
	private int caffeUltimoSvuotamento;
	
	
	public Macchinetta(String marcaMacchinetta){
		this.marcaMacchinetta = marcaMacchinetta;
	}
	
	public Macchinetta(){
		
	}
	
	public String getMarcaCialda() {
		return marcaMacchinetta;
	}

	public void setMarcaCialda(String marcaCialda) {
		this.marcaMacchinetta = marcaCialda;
	}
	
	public int getTotCaffe() {
		return totCaffe;
	}
	public void setTotCaffe(int totCaffe) {
		this.totCaffe = totCaffe;
	}
	
	public int getCaffeUltimoSvuotamento() {
		return caffeUltimoSvuotamento;
	}
	public void setCaffeUltimoSvuotamento(int caffeUltimoSvuotamento) {
		this.caffeUltimoSvuotamento = caffeUltimoSvuotamento;
	}
	
	
	public void preparazioneCaffe(String cialda) {
		if (cialda == this.marcaMacchinetta && !(caffeUltimoSvuotamento == CAPIENZA_CASSETTO)){
			System.out.println("caffè in preparazione");
			totCaffe++;
			caffeUltimoSvuotamento ++;
		}
		else if (cialda != this.marcaMacchinetta) {
			System.out.println("la cialda utilizzata non va bene per questa macchinetta.");
		}
		else if (caffeUltimoSvuotamento == CAPIENZA_CASSETTO) {
			System.out.println("bisogna svuotare il cassetto");
		}
		
	}
	
	public void svuotamentoCassetto() {
		System.out.println("il cassetto è stato svuotato");
		caffeUltimoSvuotamento = 0; 
	}


}
