package esercitazione;

public class Esercizio5 {

	public static void main(String[] args) {
		
		System.out.println(media(2.4,3.5,4.6));

	}
	
	
	public static double media(double num1, double num2, double num3) {
		double somma = num1+num2+num3;
		return (somma/3);
	}

}
