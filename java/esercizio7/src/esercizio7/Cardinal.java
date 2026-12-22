package esercizio7;

public enum Cardinal {
    N, NNE, NE, ENE, E, ESE, SE, SSE,
    S, SSO, SO, OSO, O, ONO, NO, NNO;

    public Boolean isOpposite(Cardinal puntoCardinale) {
        if (this.ordinal() == puntoCardinale.ordinal() + 8) {
            return true;
        } else if (puntoCardinale.ordinal() == this.ordinal() + 8) {
            return true;
        } else {
            return false;
        }
    }

    public static Cardinal mix(Cardinal x, Cardinal y) {
        // Non devono essere null e non devono essere opposti
        if (x != null && y != null && !x.isOpposite(y)) {

            int n = values().length;
            int diff = x.ordinal() - y.ordinal();

            // Medio salva la posizione del punto medio
            int medio = 0;

            // Controllo se la differenza è maggiore di 0
            if (diff > 0) {

                // Se è anche maggiore di 8
                if (diff > (n / 2)) {
                    diff -= n;
                    medio = x.ordinal() + Math.abs(diff / 2);

                } else {
                    medio = y.ordinal() + Math.abs(diff / 2);
                }

            } else {

                // Controlliamo se è minore di -8
                if (diff < -(n / 2)) {
                    diff += n;
                    medio = y.ordinal() + Math.abs(diff / 2);

                } else {
                    medio = x.ordinal() + Math.abs(diff / 2);
                }
            }

            // Riporta alla prima posizione se si supera n
            return values()[medio % n];
        }

        return null;
    }
}