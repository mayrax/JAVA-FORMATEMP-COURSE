package esercizio8;

public class Rectangle implements Shape, TwoDShape{
	
	public double lunghezza;
	public double altezza;
	public Point2D posizione;
	
	public Rectangle(double lunghezza, double altezza, Point2D posizione) {
		this.lunghezza = lunghezza;
		this.altezza = altezza;
		this.posizione = posizione;
	}


	@Override
	public double area() {
		return altezza * lunghezza;
	}

	@Override
	public double perimetro() {
		return 2 * (altezza + lunghezza);
	}

	@Override
	public void draw() {
		System.out.print("sto disegnando un rettangolo");
	}

}
