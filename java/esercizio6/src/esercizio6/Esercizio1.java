package esercizio6;

public class Esercizio1 {
	public static void main(String[] args) {
		
		System.out.println(somma(2,3));
		System.out.println(somma(2,3,4));
		System.out.println(somma(2.2,3.2));
		
	}
	
	public static int somma(int num1, int num2) {
		return num1 + num2;
	}
	
	public static int somma(int num1, int num2, int num3) {
		return num1 + num2 + num3;
	}
	
	
	public static double somma(double num1, double num2) {
		return num1 + num2;
	}

}
