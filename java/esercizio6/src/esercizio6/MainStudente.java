package esercizio6;

public class MainStudente {

	public static void main(String[] args) {
		
		Studente[] studenti = new Studente[3];
	    studenti[0] = new Triennale("Mario", "Rossi", 8000, 4);  
	    studenti[1] = new Triennale("Anna", "Bianchi", 20000, 3); 
	    studenti[2] = new Triennale("Luca", "Verdi", 35000, 8);
        studenti[3] = new Magistrale("Sara", "Neri", 25000, 5);  
        studenti[4] = new Magistrale("Paolo", "Gialli", 9000, 2);    

	
	    for (Studente s : studenti) {
	
	        double tassa;
	        if (s.getIsee() < 10000) {
	            tassa = 500;
	        } else if (s.getIsee() <= 30000) {
	            tassa = 700;
	        } else {
	            tassa = 1200;
	        }
	
	        
	        // fuoricorso
	        if (s instanceof Triennale) { 
	            int anniFC = Math.min(s.getAnnoCorso() - 3, 3);   
	            tassa = tassa + tassa * 0.10 * anniFC;
	        } else if (s instanceof Magistrale) {
	        		int anniFC = Math.min(s.getAnnoCorso() - 2, 2);   
	        		tassa = tassa + tassa * 0.15 * anniFC;
	        }
	
	        System.out.println(s.getNome() + ": " + tassa + " euro");
	    }

	}

}
