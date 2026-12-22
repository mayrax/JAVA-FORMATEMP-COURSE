package altro;

public class Main {

	public static void main(String[] args) {
		
		// animale
		Animale animale = new Animale();
		animale.eta = 5;
		animale.nome = "aslan";
		animale.razza = "leone";
		System.out.println("animale: " + animale.nome + ", " + animale.razza + ", " + animale.eta + " anni");
		
		// appartamento
		Appartamento appartamento = new Appartamento();
		appartamento.metratura = 75;
		appartamento.numeroLocali = 3;
		appartamento.locazione = "Via Roma 10";
		System.out.println("appartamento: " + appartamento.locazione + ", " + appartamento.metratura + " mq, " + appartamento.numeroLocali + " locali");
		
		// automobile
		Automobile automobile = new Automobile();
		automobile.targa = "AB123CD";
		automobile.marca = "fiat";
		automobile.chilometraggio = 50000;
		System.out.println("automobile: " + automobile.targa + ", " + automobile.marca + ", " + automobile.chilometraggio + " km");

		// cane
		Cane cane = new Cane("fifo", "pastore tedesco", 5);
		System.out.println("cane: " + cane.nome + ", " + cane.razza + ", " + cane.eta + " anni");
		
		// telecomando
		Telecomando telecomando = new Telecomando("samsung", "SI443", 40);
		System.out.println("telecomando: " + telecomando.marca + ", " + telecomando.modello + ", " + telecomando.numeroPulsanti + " pulsanti");
		
		// albero
		Albero albero = new Albero("Quercia", 12.5, 80);
		System.out.println("Albero: " + albero.specie + ", " + albero.altezza + " m, " + albero.etaAnni + " anni");
	}
}