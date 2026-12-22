package esercitazione2;

public class ContrattoMobile extends ContrattoTelefonico{
	
	private static double COSTO_RISPOSTA = 0.25;
	
	ContrattoMobile(long numero, String nome){
		super(numero,nome);
	}
	
	@Override
	public double costoChiamata() {
		return super.costoChiamata() + (COSTO_RISPOSTA * super.getRisposta()) ;
	}

}
