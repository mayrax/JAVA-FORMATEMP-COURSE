package com.esempio.hibernate.dao;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.esempio.hibernate.entity.Automobile;
import com.esempio.hibernate.util.HibernateUtil;

public class AutomobileDao implements InterfacciaDao<Automobile> {

    @Override
    public void insert(Automobile automobile) {
        Transaction transaction = null;
        try {
            SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
            Session session = sessionFactory.openSession();
            transaction = session.beginTransaction();

            session.merge(automobile); // inserisce l'automobile

            transaction.commit();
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
    public List<Automobile> findAll() {
        List<Automobile> listaAuto = new ArrayList<Automobile>();
        try {
            SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
            Session session = sessionFactory.openSession();

            listaAuto = session.createQuery("from Automobile", Automobile.class).list();

            session.close();
        } catch (HibernateException e) {
            e.printStackTrace();
            System.out.println("Eccezione specifica di Hibernate");
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Eccezione generica");
        }
        return listaAuto;
    }

    @Override
    public Automobile findById(int id) {
        Automobile a = null;
        try {
            SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
            Session session = sessionFactory.openSession();

            a = session.find(Automobile.class, id);

            session.close();
        } catch (HibernateException e) {
            e.printStackTrace();
            System.out.println("Eccezione specifica di Hibernate");
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Eccezione generica");
        }
        return a;
    }

    @Override
    public void update(Automobile automobile) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            Automobile a = session.find(Automobile.class, automobile.getId());
            if (a == null) {
                System.out.println("L'automobile con id " + automobile.getId() + " non esiste");
                transaction.rollback();
                return;
            }

            session.merge(automobile);
            transaction.commit();
            System.out.println("Automobile aggiornata");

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

            Automobile a = session.find(Automobile.class, id);
            if (a == null) {
                System.out.println("L'automobile con id " + id + " non esiste");
                transaction.rollback();
                return;
            }

            session.remove(a);
            transaction.commit();
            System.out.println("Automobile cancellata");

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