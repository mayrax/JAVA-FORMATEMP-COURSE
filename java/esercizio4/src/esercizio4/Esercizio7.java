package esercizio4;

public class Esercizio7 {
	public static void main(String[] args) {
		
        int somma = 0;
        int i = 1;
        while (i <= 10) {
            somma += i;
            i++;
        }
        System.out.println("Somma con while: " + somma);

        somma = 0;
        for (int j = 1; j <= 10; j++) {
            somma += j;
        }
        System.out.println("Somma con for: " + somma);
    }

}
