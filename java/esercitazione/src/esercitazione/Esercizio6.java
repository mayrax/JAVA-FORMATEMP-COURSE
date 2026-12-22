package esercitazione;

public class Esercizio6 {

	public static void main(String[] args) {
		final double PI_GRECO = 3.14;
		double raggio = 3.5;
		
		System.out.println(circonferenza(PI_GRECO,raggio));
		System.out.println(area(PI_GRECO,raggio));
	}
	
	
	public static double circonferenza(double PI_GRECO, double raggio) {
		return 2*(PI_GRECO*raggio);
	}
	
	public static double area(double PI_GRECO, double raggio) {
		return PI_GRECO * (raggio*raggio);
		
	}

}
