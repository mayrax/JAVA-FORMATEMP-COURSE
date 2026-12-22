package esercitazione;

public class Esercizio7 {

	public static void main(String[] args) {
		
		System.out.println(maggiore100(84,32));

	}
	
	
	public static boolean maggiore100(double num1, double num2) {
		if(num1 + num2 > 100){
			return true;
		}
		else {
			return false;
		}
		
	}

}
