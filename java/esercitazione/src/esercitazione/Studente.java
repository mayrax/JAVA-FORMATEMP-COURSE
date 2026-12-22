package esercitazione;

public class Studente {
	
	String nome;
	String cognome;
	int eta;
	String classe;
	char sezione;
	double votoMedio;
	int numeroAssenze;
	String materiaPreferita;
	
	
	Studente(){
		
	}
	
	public Studente(String nome, String cognome, int eta, String classe, char sezione, double votoMedio, int numeroAssenze,String materiaPreferita) {
		
		this.nome = nome;
		this.cognome = cognome;
		this.eta = eta;
		this.classe = classe;
		this.sezione = sezione;
		this.votoMedio = votoMedio;
		this.numeroAssenze = numeroAssenze;
		this.materiaPreferita = materiaPreferita;
	}
	
	public Studente(String nome, String classe, double votoMedio) {
		this.nome = nome;
		this.classe = classe;
		this.votoMedio = votoMedio;
		
	}
		 

}
