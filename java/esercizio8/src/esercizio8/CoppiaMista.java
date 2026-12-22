package esercizio8;

public class CoppiaMista<T, U> {

    private T uno;
    private U due;

    // Salva i due elementi
    public void salva(T uno, U due) {
        this.uno = uno;
        this.due = due;
    }

    // Restituisce il primo elemento
    public T getUno() {
        return uno;
    }

    // Restituisce il secondo elemento
    public U getDue() {
        return due;
    }
}



