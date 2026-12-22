package geometria;

public class Quadrato extends FiguraGeometrica{
	
	public double lato;
	
	public Quadrato(double lato) {
		this.lato = lato;
	}

	@Override
	public double calcolaArea() {
		return lato * lato;
	}

	@Override
	public double calcolaPerimetro() {
		return 4*lato; 
	}

}
