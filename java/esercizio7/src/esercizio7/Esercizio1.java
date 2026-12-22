package esercizio7;

public class Esercizio1 {

	public static void main(String[] args) {
		int intero = 2;
		Object nuova;
		
		try {
			nuova = (Object)intero;
			System.out.println((String)nuova);
		}
		catch (ClassCastException e){
			System.out.println("impossibile assegnare questo valore");
			e.printStackTrace();
		}

	}

}
