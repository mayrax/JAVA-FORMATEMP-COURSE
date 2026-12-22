package esercizio7;

public class Esercizio3 {

	public static void main(String[] args) {
		
		
		int [] gruppo = {10,20,30};
		
		
		try {
			for(int i = 0; i < 5; i++) {
				System.out.println(gruppo[i]);
			}
			
		}
		
		catch(ArrayIndexOutOfBoundsException e){
			System.out.println("l'array è più piccolo di 5 elementi");
			e.printStackTrace();
		}
		
		catch(Exception e){
			System.out.println("c'è stato un altro errore diverso dal numero di elementi dell'array");
			e.printStackTrace();
		}
 
	}

}
