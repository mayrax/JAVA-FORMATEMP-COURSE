package esercitazione;

public class Esercizio10 {

	public static void main(String[] args) {
		int num1 = 12;
		int num2 = 10;
		
		System.out.println(maggmin(num1, num2));	
	}
	
	
	public static boolean maggmin(int num1, int num2) {
		if(num1 > num2) { 
			return true;
		}
		else {
			return false;
		}
		
	}


}
