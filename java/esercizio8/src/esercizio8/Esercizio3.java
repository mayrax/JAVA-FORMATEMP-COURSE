package esercizio8;

import java.util.HashMap;
import java.util.Scanner;

public class Esercizio3 {

	public static void main(String[] args) {
		
		 Scanner input = new Scanner(System.in);
		 
		 HashMap<Integer, String> mappa = new HashMap<>();
		 
		 int chiave;
		 String valore;
		 int chiaveStampa;
		 
	
		 for(int i = 0; i<=2; i++) {
			 System.out.println("immettere la chiave");
			 chiave = input.nextInt();
			 
			 System.out.println("immettere il valore");
			 valore = input.next();
			 
			 mappa.put(chiave, valore);
		 }
		 
		 System.out.println("scegliere una chiave per stampare il valore");
		 chiaveStampa = input.nextInt();
		
		 
		 System.out.print("il valore della chiave scelta è: " + mappa.get(chiaveStampa));

	}

}
