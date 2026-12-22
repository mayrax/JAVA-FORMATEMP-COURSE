package matematica;

public class EsempioSomma {

	public static void main(String[] args) {

		somma(5,8);
		divisione(6,3);
		moltiplicazione(6,2);
		sottrazione(6,3);

	}
	
	public static void somma(int numero1, int numero2) {
		System.out.println(numero1 + numero2);
	}
	
	public static void divisione(int numero1, int numero2) {
		System.out.println(numero1 / numero2);
	}
	
	public static void moltiplicazione(int numero1, int numero2) {
		System.out.println(numero1 * numero2);
	}
	
	public static void sottrazione(int numero1, int numero2) {
		System.out.println(numero1 - numero2);
	}

}
