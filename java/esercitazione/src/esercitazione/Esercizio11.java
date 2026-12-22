package esercitazione;

public class Esercizio11 {

	public static void main(String[] args) {
		
		System.out.println(sequenza(1,5,3));

	}
	
	public static boolean sequenza(int num1,int num2,int num3) {
		
		if(num1< num2 && num2 < num3) {
			return true;
		}
		else {
			return false;
		}
			
	}

}
