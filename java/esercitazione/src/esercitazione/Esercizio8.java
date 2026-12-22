package esercitazione;

public class Esercizio8 {

	public static void main(String[] args) {
		
		int num1 = 8;
				
		if (intervallo(num1) == true) {
			System.out.println(num1);
		}
		else {
			System.out.println("errore");
		}

	}
	
	
	public static boolean intervallo(int num1) {
		if(0 <= num1  && num1 <=10) { 
			return true;
		}
		else {
			return false;
		}
		
	}

}
