package esercizio7;

public class Esercizio5 {

	public static void main(String[] args) {
		
		int numero = 78;
		int [] sottraendi = {4,12,5,57};
		
		try {
			int result = sottrazione(numero,sottraendi);
			System.out.println(result);
		}
		
		catch(Esercizio5Exception e) {
			System.out.println(e.getMessaggio());
		}

	}
	
	
	public static int sottrazione(int numero, int [] sottraendi) throws Esercizio5Exception{ 
		
		for (int i: sottraendi) {
			numero= numero - i;
		}
		
		if (numero < 0) {
			throw new Esercizio5Exception("il numero è sotto lo zero");
		
		}	
		
		return numero;
		
	}
	

}
