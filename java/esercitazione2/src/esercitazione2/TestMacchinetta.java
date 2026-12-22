package esercitazione2;

public class TestMacchinetta {

	public static void main(String[] args) {
		
		Macchinetta mac = new Macchinetta("illy");
		Macchinetta mac1 = new Macchinetta("nespresso");
		
		mac.preparazioneCaffe("illy"); 
		mac.preparazioneCaffe("illy");
		mac.preparazioneCaffe("illy");
		mac.preparazioneCaffe("illy");
		mac.preparazioneCaffe("illy");
		mac.preparazioneCaffe("illy"); //6 bisogna svuotare il cassetto
		
		mac.preparazioneCaffe("nespresso"); // la cialda non va bene
		mac1.preparazioneCaffe("nespresso");
		mac1.preparazioneCaffe("nespresso");
		
		mac.svuotamentoCassetto();
		
		mac.preparazioneCaffe("illy");
		
		System.out.println(mac.getTotCaffe());
		System.out.println(mac1.getTotCaffe());
		
		System.out.println(mac.getCaffeUltimoSvuotamento());

	}

}
