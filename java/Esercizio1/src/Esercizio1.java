
public class Esercizio1 {

	public static void main(String[] args) {
	
		saluto();
		somma(5,8);
		elenco();
		elencoCompatto();
		rettangolo();
		
	}
	
	
	public static void saluto() {
		System.out.println("Bonjour");
	}
	
	public static void somma(int numero1, int numero2) {
		System.out.println(numero1 + numero2);
	}
	
	
	public static void elenco() {
		System.out.println("Lista della spesa:");
        System.out.println("Pane");
        System.out.println("Latte");
        System.out.println("Pasta");
        System.out.println("Uova");
	}
	
	public static void elencoCompatto() {
		System.out.print("Lista della spesa:");
        System.out.print("Pane" + ",");
        System.out.print("Latte" + ",");
        System.out.print("Pasta" + ",");
        System.out.println("Uova");
	}
	
	
	public static void rettangolo() {
		System.out.println("+-------+");
        System.out.println("| Arturo |");
        System.out.println("+-------+");
		     
	}

}
