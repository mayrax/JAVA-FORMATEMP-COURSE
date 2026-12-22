package esercizio3;

public class TestViaggio {
	public static void main(String[] args) {

		Viaggio viaggio = new Viaggio("Parigi", 5, 800.0);
		viaggio.stampaInfo();
		System.out.println("Costo al giorno: " + viaggio.costoGiornaliero());
		viaggio.giorniSenzaTragitto(10);
		viaggio.stampaInfo();
	}

}
