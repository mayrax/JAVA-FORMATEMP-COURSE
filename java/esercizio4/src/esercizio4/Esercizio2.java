package esercizio4;

public class Esercizio2 {
 public static void main(String[] args) {
        char c = 'e';
        char minuscola = Character.toLowerCase(c);

       if (minuscola == 'a' || minuscola == 'e' || minuscola == 'i' || minuscola == 'o' || minuscola == 'u') {
    	   	System.out.println(c + " è una vocale.");
        } else {
            System.out.println(c + " è una consonante.");
        }
    }

}
