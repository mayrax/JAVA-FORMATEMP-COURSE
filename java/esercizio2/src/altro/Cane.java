package altro;

public class Cane {
	String nome;
    String razza;
    int eta;
    
    
    //costruttore vuoto
 		public Cane() {
 			
 		}
    
    //costruttore parametrizzato
    public Cane(String nome, String razza, int eta) {
        this.nome = nome;
        this.razza = razza;
        this.eta = eta;
    }

}
