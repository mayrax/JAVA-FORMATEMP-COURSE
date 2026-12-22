package com.esempio.hibernate;

import java.util.List;

import com.esempio.hibernate.dao.AutomobileDao;
import com.esempio.hibernate.dao.PersonaDao;
import com.esempio.hibernate.entity.Automobile;
import com.esempio.hibernate.entity.Persona;
import com.esempio.hibernate.util.HibernateUtil;

public class Main {

    public static void main(String[] args) {

        PersonaDao personaDao = new PersonaDao();
        AutomobileDao automobileDao = new AutomobileDao();

        // 5 persone
        personaDao.insert(new Persona("Mario", "Rossi", "Via Roma 1, Milano", "Ingegnere", 35));
        personaDao.insert(new Persona("Laura", "Bianchi", "Via Verdi 5, Torino", "Medico", 42));
        personaDao.insert(new Persona("Luca", "Verdi", "Via Dante 10, Roma", "Avvocato", 29));
        personaDao.insert(new Persona("Anna", "Neri", "Via Garibaldi 3, Napoli", "Insegnante", 51));
        personaDao.insert(new Persona("Paolo", "Gialli", "Via Mazzini 8, Bologna", "Architetto", 38));

        // 5 automobili
        automobileDao.insert(new Automobile("Fiat", "Panda", "AB123CD", "ZFA1234567890", "Anteriore"));
        automobileDao.insert(new Automobile("BMW", "X3", "EF456GH", "WBA9876543210", "Integrale"));
        automobileDao.insert(new Automobile("Audi", "A4", "IJ789KL", "WAU1112223334", "Anteriore"));
        automobileDao.insert(new Automobile("Jeep", "Renegade", "MN012OP", "ZAC5556667778", "Integrale"));
        automobileDao.insert(new Automobile("Alfa Romeo", "Giulia", "QR345ST", "ZAR9990001112", "Posteriore"));

        // findAll
        System.out.println("--- PERSONE ---");
        List<Persona> persone = personaDao.findAll();
        for (Persona p : persone) {
            System.out.println(p);
        }

        System.out.println("--- AUTOMOBILI ---");
        List<Automobile> auto = automobileDao.findAll();
        for (Automobile a : auto) {
            System.out.println(a);
        }

        // findById + update (sulla prima persona)
        Persona p1 = personaDao.findById(persone.get(0).getId());
        System.out.println("Trovata: " + p1);
        p1.setEta(36);
        personaDao.update(p1);
        System.out.println("Dopo update: " + personaDao.findById(p1.getId()));

        // delete (decommenta per provarlo)
        // automobileDao.delete(auto.get(0).getId());

        // chiude la SessionFactory
        HibernateUtil.shutdown();
    }
}