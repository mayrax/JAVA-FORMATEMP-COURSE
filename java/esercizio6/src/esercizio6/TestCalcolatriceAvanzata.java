package esercizio6;

import java.util.Scanner;


public class TestCalcolatriceAvanzata extends CalcolatriceAvanzata{

	public static void main(String[] args) {
		
		Scanner operazione = new Scanner(System.in);
		
		System.out.println("inserire l'operazione da svolgere");
		
		String op = operazione.next();
		
		
		System.out.println("Quanti numeri?");
		int n = operazione.nextInt();

		double[] numeri = new double[n];
		for (int i = 0; i < n; i++) {
			System.out.println("inserire il numero " + (i+1));
		    numeri[i] = operazione.nextDouble();
		}
	 	
		
		
		double risultato;
        switch (op) {
            case "somma":
                risultato = CalcolatriceAvanzata.somma(numeri);
                break;
            case "sottrazione":
                risultato = CalcolatriceAvanzata.sottrazione(numeri);
                break;
            case "moltiplicazione":
                risultato = CalcolatriceAvanzata.moltiplicazione(numeri);
                break;
            case "divisione":
                risultato = CalcolatriceAvanzata.divisione(numeri);
                break;
            default:
                System.out.println("Operazione non valida.");
                operazione.close();
                return;
        }

        System.out.println("risultato: " + risultato);
        operazione.close();
    }
	
}




