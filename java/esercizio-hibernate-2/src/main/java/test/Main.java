package test;

import java.util.List;

import dao.CorsoDao;
import dao.StudenteDao;
import entity.Corso;
import entity.Matricola;
import entity.Studente;

public class Main {

    public static void main(String[] args) {

        CorsoDao corsoDao = new CorsoDao();
        StudenteDao studenteDao = new StudenteDao();

        // 1) 5 corsi
        Corso c1 = new Corso("Java", "Programmazione a oggetti con Java");
        Corso c2 = new Corso("SQL", "Basi di dati relazionali");
        Corso c3 = new Corso("Web", "HTML, CSS e JavaScript");
        Corso c4 = new Corso("Reti", "Fondamenti di reti di computer");
        Corso c5 = new Corso("Sistemi", "Sistemi operativi");
        corsoDao.save(c1);
        corsoDao.save(c2);
        corsoDao.save(c3);
        corsoDao.save(c4);
        corsoDao.save(c5);

        // 2) 5 studenti, ognuno con la sua matricola e alcuni corsi
        Studente s1 = new Studente("Mario", "Rossi");
        s1.setMatricola(new Matricola("M001"));
        s1.aggiungiCorso(c1);
        s1.aggiungiCorso(c2);

        Studente s2 = new Studente("Luca", "Bianchi");
        s2.setMatricola(new Matricola("M002"));
        s2.aggiungiCorso(c1);
        s2.aggiungiCorso(c3);

        Studente s3 = new Studente("Anna", "Verdi");
        s3.setMatricola(new Matricola("M003"));
        s3.aggiungiCorso(c2);
        s3.aggiungiCorso(c4);

        Studente s4 = new Studente("Giulia", "Neri");
        s4.setMatricola(new Matricola("M004"));
        s4.aggiungiCorso(c3);
        s4.aggiungiCorso(c5);

        Studente s5 = new Studente("Paolo", "Gialli");
        s5.setMatricola(new Matricola("M005"));
        s5.aggiungiCorso(c1);
        s5.aggiungiCorso(c5);

        studenteDao.save(s1);
        studenteDao.save(s2);
        studenteDao.save(s3);
        studenteDao.save(s4);
        studenteDao.save(s5);

        // 3) READ: stampo tutto
        System.out.println("\n===== ELENCO STUDENTI =====");
        List<Studente> studenti = studenteDao.findAll();
        for (Studente s : studenti) {
            System.out.println(s.getNome() + " " + s.getCognome()
                    + " - matricola: " + s.getMatricola().getMatricola());
            for (Corso c : s.getCorsi()) {
                System.out.println("    corso: " + c.getDenominazione());
            }
        }

        // 4) UPDATE
        Studente daModificare = studenteDao.findById(s1.getId());
        daModificare.setCognome("Rossi-Modificato");
        studenteDao.update(daModificare);
        System.out.println("\nDopo update: " + studenteDao.findById(s1.getId()).getCognome());

        // 5) DELETE (elimina anche la sua matricola, per via del cascade)
        studenteDao.delete(s5.getId());
        System.out.println("Studenti rimasti: " + studenteDao.findAll().size());
    }
}