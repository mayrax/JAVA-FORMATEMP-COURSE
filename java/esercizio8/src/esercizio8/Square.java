package esercizio8;

public class Square extends Rectangle {
	
	// essendo un rettangolo vale anche qua la stessa formula di area e perimetro

	public Square(double lato, Point2D posizione) {
		super(lato, lato, posizione);
	}
	

	@Override
	public void draw() {
		System.out.print("sto disegnando un quadrato");
	}

}
