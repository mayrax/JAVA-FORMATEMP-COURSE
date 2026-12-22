package esercizio8;

import java.util.HashSet;
import java.util.Scanner;

public class Esercizio2 {

	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		// come arraylist ma non accetta duplicati
		HashSet<Integer> numeri = new HashSet<>();
		
		
		System.out.println("Inserisci dei numeri (0 per terminare):");
		
		int numero;
		
		do {
			System.out.print("Inserisci un numero: ");
	    	numero = input.nextInt();
	    	numeri.add(numero);
		
		}
							
		while (numero != 0);
		
		input.close();
		
		System.out.println("la lista dei numeri è questa: ");
		System.out.println(numeri);
		
	
	}

}
