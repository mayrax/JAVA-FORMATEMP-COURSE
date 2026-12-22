package esercizio5;

public class ArrayOperations {

	public static void main(String[] args) {
		
		int [] numeri = {1,2,3,5,0};
		
		numNegativi(numeri);
		System.out.println(sommaArray(numeri));
		System.out.println(mediaArray(numeri));
		inArray(numeri);
		System.out.println(maxNumber(numeri));

	}
	
	
	public static void numNegativi(int[] numeri) {
	    for (int n : numeri) {
	        if (n < 0) {
	            System.out.println("L'array contiene numeri negativi");
	        }
	    }
	}

	
	
	public static int sommaArray(int[] numeri) {
	    int somma = 0;
	    for (int n : numeri) {
	        somma += n;
	    }
	    return somma;
	}
	

	
	public static double mediaArray(int[] numeri) {
	    double somma = 0;
	    for (int n : numeri) {
	        somma += n;
	    }
	    return somma / numeri.length;
	}
	
	

	public static void inArray(int[] numeri) {
	    int numero = 9;
	    for (int n : numeri) {
	        if (n == numero) {
	            System.out.println("Il numero è presente nell'array");
	        }
	    }
	}
	
	
	public static int maxNumber(int [] numeri) {
		int max = 0;
		for(int n: numeri) {
			if (n > max) {
				max = n;
			}
		}
		
		return max;
	}
	
}
