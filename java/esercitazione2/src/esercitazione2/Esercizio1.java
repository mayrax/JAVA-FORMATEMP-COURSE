package esercitazione2;

import java.util.ArrayList;
import java.util.Scanner;

public class Esercizio1 {

	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		ArrayList<Integer> numeri = new ArrayList<>();
		
		System.out.println("Inserisci dei numeri di valore descrescente (crescente per terminare):");
		
		
		int numero;
		
		while (true) {
			System.out.print("Inserisci dei numeri sempre più piccoli: ");
			numero = input.nextInt();
			if(numeri.isEmpty() || numero < numeri.get(numeri.size() -1)) {
		    	numeri.add(numero);
		    	
			}else {
				break;
			}
			
		}
		
		
		input.close();
		
		System.out.println("la lista ha " + numeri.size() + " elementi");
		
		int somma = 0;
		
		for (int n : numeri) {
			somma += n;
		}
		
		System.out.println("la media dei numeri è " + somma/numeri.size());
		

	}

}
