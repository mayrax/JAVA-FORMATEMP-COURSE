package esercitazione;

public class Main_13_14_15 {

	public static void main(String[] args) {
		
		// studente
		
		Studente stud1 = new Studente("Marco","fisica", 24.2);
		
		Studente stud2 = new Studente();
		
		Studente stud3 = new Studente("Mario", "Rossi", 16, "3", 'C', 21.5, 4, "Informatica");
		
		
		// conto corrente 
		
		ContoCorrente conto1 = new ContoCorrente("Revolut","Marco", "IT632948032DLKJSLF");
		
		ContoCorrente conto2 = new ContoCorrente();
		
		ContoCorrente conto3 = new ContoCorrente("Intesa", "Mario","Rossi", 30, "IT632948032DLKJSLF", 1530.50, 3, 10);
		
		
		conto1.nomeBanca = "Conto arancio";
		conto3.giorniUltimoVersamento = 5;
		
		System.out.println(conto1.nomeBanca);
		System.out.println(conto3.giorniUltimoVersamento);
		
	}
	

}
