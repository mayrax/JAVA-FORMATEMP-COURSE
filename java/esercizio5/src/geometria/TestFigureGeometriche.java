package geometria;

public class TestFigureGeometriche {
	
	public static void main(String[] args) {
		
		Triangolo triangolo = new Triangolo(3,4,5,4);
		
		Cerchio cerchio = new Cerchio(8);
		
		Quadrato quadrato = new Quadrato(6);
		
		
		// area
		System.out.println(triangolo.calcolaArea());
		System.out.println(cerchio.calcolaArea());
		System.out.println(quadrato.calcolaArea());
		
		// perimetro
		System.out.println(triangolo.calcolaPerimetro());
		System.out.println(cerchio.calcolaPerimetro());
		System.out.println(quadrato.calcolaPerimetro());
	}

}
