package esercitazione2;

public class TestContrattoTelefonico {

	public static void main(String[] args) {
		ContrattoTelefonico ct = new ContrattoTelefonico(32423434234L, "gianni");
		
		ContrattoFisso cf = new ContrattoFisso(36623421298L, "marco", "via martini 12, milano");
		
		ContrattoMobile cm = new ContrattoMobile(38823424401L, "luigi");

		
		System.out.println("metodi contratto telefonico");
		System.out.println("---------------------------");
		
		ct.chiamata(36623421298L, 200);
		ct.risposta();
		ct.risposta(); // seconda risposta
		System.out.println(ct.costoChiamata());
		System.out.println(ct.getChiamata());
		System.out.println(ct.getRisposta());
		
		
		System.out.println("metodi contratto fisso");
		System.out.println("---------------------------");
		
		cf.chiamata(36623421298L, 200);
		cf.chiamata(36623421298L, 100); // seconda chiamata
		cf.risposta();
		System.out.println(cf.costoChiamata());
		System.out.println(cf.getChiamata());
		System.out.println(cf.getRisposta());
		
		
		System.out.println("metodi contratto fisso");
		System.out.println("---------------------------");
		
		cm.chiamata(36623421298L, 200);
		cm.risposta();
		cm.risposta(); // prezzo sale 0.25 con risposta
		System.out.println(cm.costoChiamata());
		System.out.println(cm.getChiamata());
		System.out.println(cm.getRisposta());

		
	}

}
