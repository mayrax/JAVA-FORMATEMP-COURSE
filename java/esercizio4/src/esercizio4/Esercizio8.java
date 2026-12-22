package esercizio4;
import java.util.Scanner;

public class Esercizio8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Inserisci un numero da 1 a 10: ");
        int numero = sc.nextInt();

        if (numero < 1 || numero > 10) {
            System.out.println("Numero non valido: deve essere compreso tra 1 e 10.");
        } else {
            System.out.println("Tabellina del " + numero + ":");
            for (int i = 1; i <= 10; i++) {
                System.out.println(numero + " x " + i + " = " + (numero * i));
            }
        }

        sc.close();
    }
}


