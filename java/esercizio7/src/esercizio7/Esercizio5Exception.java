package esercizio7;

public class Esercizio5Exception extends Exception{
	
	private String messaggio;
	
	
	public Esercizio5Exception(String messaggio) {
		this.messaggio = messaggio;
	}
	
	public String getMessaggio() {
		return messaggio;
	}
	
}
