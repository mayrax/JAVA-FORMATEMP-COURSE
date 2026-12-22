package esercizio8;

import java.util.ArrayList;

public class Esercizio4 {

	public static void main(String[] args) {
		
		ArrayList<String> nomi = new ArrayList<>();

	    // inserimento dei nomi
	    nomi.add("Balto");
	    nomi.add("Rex");
	    nomi.add("pluto");
	    nomi.add("aslan");

	    // stampa con lambda
	    nomi.forEach(nome -> System.out.println(nome));
		
	}

}
