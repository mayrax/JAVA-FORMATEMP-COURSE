package esercitazione;

public class Esercizio12 {

	public static void main(String[] args) {
		tipoTriangolo(3,3,2);
	}
	
	public static void tipoTriangolo(int lato1, int lato2, int lato3) {
	    if (lato1 == lato2 && lato2 == lato3) {
	    		System.out.println("tiangolo equilatero");
	    } else if (lato1 == lato2 || lato2 == lato3 || lato1 == lato3) {
	    		System.out.println("triangolo isoscele");
	    } else {
	    	System.out.println("triangolo scaleno");
	    }
		
	}

}
