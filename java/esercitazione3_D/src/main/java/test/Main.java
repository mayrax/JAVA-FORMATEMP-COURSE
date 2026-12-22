package test;

import dao.GiocoDaTavoloDao;
import entity.GiocoDaTavolo;
import entity.Partecipante;

public class Main {

    public static void main(String[] args) {

        GiocoDaTavoloDao giocoDao = new GiocoDaTavoloDao();

        // 1. Creo i giochi
        GiocoDaTavolo catan = new GiocoDaTavolo("Catan", "Kosmos", 3, 4, 10);
        GiocoDaTavolo risiko = new GiocoDaTavolo("Risiko", "Editrice Giochi", 2, 6, 10);

        // 2. Creo i partecipanti e li collego ai giochi
        catan.addPartecipante(new Partecipante("Mario", "Rossi", 25));
        catan.addPartecipante(new Partecipante("Luca", "Bianchi", 30));
        risiko.addPartecipante(new Partecipante("Anna", "Verdi", 22));

        // 3. Salvo (il cascade salva anche i partecipanti)
        giocoDao.save(catan);
        giocoDao.save(risiko);

        // 4. Leggo dal DB
        System.out.println("---- Giochi nel DB ----");
        for (GiocoDaTavolo g : giocoDao.findAll()) {
            System.out.println(g);
            for (Partecipante p : g.getPartecipanti()) {
                System.out.println("    " + p);
            }
        }
    }
}