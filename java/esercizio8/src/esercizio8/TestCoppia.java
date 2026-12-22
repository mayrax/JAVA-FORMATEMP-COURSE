package esercizio8;


public class TestCoppia {
	
    public static void main(String[] args) {
    	
    CoppiaMista<Integer, String> coppia = new CoppiaMista<>();
    
    coppia.salva(10, "ciao");
    
    System.out.println("Primo elemento: " + coppia.getUno());
    System.out.println("Secondo elemento: " + coppia.getDue());
    
    
	}

}
