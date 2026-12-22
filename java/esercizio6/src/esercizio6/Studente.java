package esercizio6;

public abstract class Studente {
	
    private String nome;
    private String cognome;
    private double isee;
    private int annoCorso;

    public Studente(String nome, String cognome, double isee, int annoCorso) {
        this.nome = nome;
        this.cognome = cognome;
        this.isee = isee;
        this.annoCorso = annoCorso;
    }

    public String getNome() { 
    		return nome; 
    	}
    
    public String getCognome() { 
    		return cognome; 
    }
    
    public double getIsee() { 
    		return isee; 
    	}
    
    public int getAnnoCorso() { 
    		return annoCorso; 
    	}
    
}
