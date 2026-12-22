package esercitazione2;

import java.util.ArrayList;
import java.util.Scanner;

public class Esercizio2 {

	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		ArrayList<Integer> numeri = new ArrayList<>();
		
		
		System.out.println("Inserisci dei numeri (0 per terminare):");
		
		
		int numero;
		
		do {
			System.out.print("Inserisci dei numeri: ");
	    	numero = input.nextInt();
	    	if (numero != 0) {
	    		numeri.add(numero);
	    	}
	    	
		}
							
		while (numero != 0);
		
		
		
		input.close();
		
		System.out.println(numeri);
		
		int somma = 0;
		int massimo = numeri.get(0);
		
		for (int n : numeri) {
			somma += n;
			massimo = Math.max(n, massimo);
		}
		
		System.out.println("la media dei numeri è " + somma/numeri.size());
		System.out.println("il numero più grande è "+ massimo);
		
	}

}
