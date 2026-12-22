package esercizio7;

public class Esercizio4 {

	public static void main(String[] args) {
		
		try {
			
			String s = null;
			int l = s.length();
			
		}
		
		catch(java.lang.NullPointerException e){
			System.out.println("la variabile assegnata non ha una reference in memoria");
			e.printStackTrace();
		}
		
	}

}
