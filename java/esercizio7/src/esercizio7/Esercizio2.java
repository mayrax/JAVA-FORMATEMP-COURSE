package esercizio7;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Esercizio2 {

	public static void main(String[] args) {
		
		
		try {
			System.out.println("inserire un numero con la virgola");
			
			Scanner sc = new Scanner(System.in);
			double valore = sc.nextDouble();
			System.out.println("il valore immesso è : " + valore);
			sc.close();
		}
		
		catch (InputMismatchException e){
			System.out.println("il valore deve essere double!");
		}
				
	}

}
