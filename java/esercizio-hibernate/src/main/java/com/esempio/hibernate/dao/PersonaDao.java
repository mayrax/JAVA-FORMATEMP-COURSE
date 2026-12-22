package com.esempio.hibernate.dao;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.esempio.hibernate.entity.Persona;
import com.esempio.hibernate.util.HibernateUtil;

public class PersonaDao implements InterfacciaDao<Persona> {

    @Override
    public void insert(Persona persona) {
        Transaction transaction = null;
        try {
            // Creare la sessione col DB
            SessionFactory sessionFactory = HibernateUtil.getSessionFactory();

            // aprire la sessione
            Session session = sessionFactory.openSession();

            // iniziare la transazione
            transaction = session.beginTransaction();

            session.merge(persona); // inserisce la persona

            transaction.commit(); // rende persistenti i dati
            session.close();
        } catch (HibernateException e) {
            e.printStackTrace();
            System.out.println("Eccezione specifica di Hibernate");
            if (transaction != null) transaction.rollback();
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Eccezione generica");
            if (transaction != null) transaction.rollback();
        }
    }

    @Override
    public List<Persona> findAll() {
        List<Persona> listaPersone = new ArrayList<Persona>();
        try {
            SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
            Session session = sessionFactory.openSession();

            // Query HQL
            listaPersone = session.createQuery("from Persona", Persona.class).list();

            session.close();
        } catch (HibernateException e) {
            e.printStackTrace();
            System.out.println("Eccezione specifica di Hibernate");
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Eccezione generica");
        }
        return listaPersone;
    }

    @Override
    public Persona findById(int id) {
        Persona p = null;
        try {
            SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
            Session session = sessionFactory.openSession();

            // find() recupera la Persona passandogli la classe e l'id (null se non esiste)
            p = session.find(Persona.class, id);

            session.close();
        } catch (HibernateException e) {
            e.printStackTrace();
            System.out.println("Eccezione specifica di Hibernate");
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Eccezione generica");
        }
        return p;
    }

    @Override
    public void update(Persona persona) {
        Transaction transaction = null;
        // Try-with-resources -> chiude in automatico la sessione
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            // controlliamo se la persona esiste
            Persona p = session.find(Persona.class, persona.getId());
            if (p == null) {
                System.out.println("La persona con id " + persona.getId() + " non esiste");
                transaction.rollback();
                return;
            }

            session.merge(persona); // aggiorna i dati
            transaction.commit();
            System.out.println("Persona aggiornata");

        } catch (HibernateException e) {
            e.printStackTrace();
            System.out.println("Eccezione specifica di Hibernate");
            if (transaction != null) transaction.rollback();
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Eccezione generica");
            if (transaction != null) transaction.rollback();
        }
    }

    @Override
    public void delete(int id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            Persona p = session.find(Persona.class, id);
            if (p == null) {
                System.out.println("La persona con id " + id + " non esiste");
                transaction.rollback();
                return;
            }

            session.remove(p);
            transaction.commit();
            System.out.println("Persona cancellata");

        } catch (HibernateException e) {
            e.printStackTrace();
            System.out.println("Eccezione specifica di Hibernate");
            if (transaction != null) transaction.rollback();
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Eccezione generica");
            if (transaction != null) transaction.rollback();
        }
    }
}