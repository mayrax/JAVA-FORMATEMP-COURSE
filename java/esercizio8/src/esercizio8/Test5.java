package esercizio8;

public class Test5 {

	public static void main(String[] args) {
		
		Point2D puntoRet = new Point2D(10, 20);
		Rectangle ret = new Rectangle(3.4, 5.7, puntoRet);
		
		ret.draw();
		
		System.out.println();
		System.out.println(ret.area());
		System.out.println(ret.perimetro());
		
		Point2D puntoQuad = new Point2D(15, 40);
		Square quad = new Square(3.4, puntoQuad);
		
		quad.draw();
		
		System.out.println();
		System.out.println(quad.area());
		System.out.println(quad.perimetro());

	}

}
