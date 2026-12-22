package esercizio8;

import java.util.ArrayList;
import java.util.Scanner;

public class Esercizio1 {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		ArrayList<Integer> numeri = new ArrayList<>();
		
		System.out.println("Inserisci dei numeri (0 per terminare):");
		
		
		int numero;
		
		do {
			System.out.print("Inserisci dei numeri: ");
	    	numero = input.nextInt();
	    	numeri.add(numero);
		
		}
							
		while (numero != 0);
		
		input.close();
		
		System.out.println("la lista dei numeri è questa: ");
		System.out.println(numeri);
		
	}

}

