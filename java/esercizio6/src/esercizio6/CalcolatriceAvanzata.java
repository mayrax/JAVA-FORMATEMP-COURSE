package esercizio6;

public class CalcolatriceAvanzata {
	
	
	// somma
	
	public static double somma(double num1, double num2) {
		return num1 + num2;
	}
	
	public static double somma(double num1, double num2, double num3) {
		return num1 + num2 + num3;
	}
	
	public static double somma(double [] numeri) {
		double somma = 0;
		for(double n: numeri) {
			somma += n;
		}
		
		return somma;
	}
	
	
	// sottrazione
	
	public static double sottrazione(double num1, double num2) {
        return num1 - num2;
    }

    public static double sottrazione(double num1, double num2, double num3) {
        return num1 - num2 - num3;
    }

    public static double sottrazione(double[] numeri) {
        double sottrazione = numeri[0];           
        for (int i = 1; i < numeri.length; i++) {
        	sottrazione -= numeri[i];             
        }
        return sottrazione;
    }
    
    
    // moltiplicazione
    
    public static double moltiplicazione(double num1, double num2) {
		return num1 * num2;
	}
	
	public static double moltiplicazione(double num1, double num2, double num3) {
		return num1 * num2 * num3;
	}
	
	public static double moltiplicazione(double [] numeri) {
		double moltiplicazione = 1;
		for(double n: numeri) {
			moltiplicazione *= n;
		}
		
		return moltiplicazione;
	}
	
	
	
	// divisione
	
	
	public static double divisione(double num1, double num2) {
        return num1 - num2;
    }

    public static double divisione(double num1, double num2, double num3) {
        return num1 - num2 - num3;
    }
    
    public static double divisione(double [] numeri) {
    		double divisione = numeri[0];
    		for(int i = 1;  i < numeri.length; i++) {
    			divisione -= numeri[i];
    		}
    		
    		return divisione;
    		
    }


}
