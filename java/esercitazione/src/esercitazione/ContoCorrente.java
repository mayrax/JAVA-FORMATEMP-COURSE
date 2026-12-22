package esercitazione;

public class ContoCorrente {

	String nomeBanca;
    String nomeUtente;
    String cognomeUtente;
    int etaUtente;
    String iban;
    double saldoDisponibile;
    int giorniUltimoPrelievo;
    int giorniUltimoVersamento;
    
    
    public ContoCorrente() {}
    
    
    public ContoCorrente(String nomeBanca, String nomeUtente, String cognomeUtente, int etaUtente, String iban, double saldoDisponibile, int giorniUltimoPrelievo, int giorniUltimoVersamento) {
		this.nomeBanca = nomeBanca;
		this.nomeUtente = nomeUtente;
		this.cognomeUtente = cognomeUtente;
		this.etaUtente = etaUtente;
		this.iban = iban;
		this.saldoDisponibile = saldoDisponibile;
		this.giorniUltimoPrelievo = giorniUltimoPrelievo;
		this.giorniUltimoVersamento = giorniUltimoVersamento;
	}
    
    
    public ContoCorrente(String nomeBanca, String nomeUtente, String iban) {
		this.nomeBanca = nomeBanca;
		this.nomeUtente = nomeUtente;
		this.iban = iban;
    }
    

}

