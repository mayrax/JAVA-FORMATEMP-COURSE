package esercitazione;

public class Esercizio9 {

	public static void main(String[] args) {
		int num1 = 89;
		
		check(num1);

	}
	
	
	public static void check(int num1) {
		if (num1 == 26) {
			System.out.println("il numero è uguale di 26");
		}
		else if ((num1 > 26)) {
			System.out.println("il numero è maggiore di 26");
		}
		else {
			System.out.println("il numero è minore di 26");
		}

	}

}
