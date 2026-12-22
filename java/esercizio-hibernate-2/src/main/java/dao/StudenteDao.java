package dao;

import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;

import util.HibernateUtil;
import entity.Studente;

public class StudenteDao implements InterfacciaDao<Studente>{

	@Override
	public void save(Studente studente) {
		Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.persist(studente);
            tx.commit();
            System.out.println("Aggiunto studente");
        }catch (HibernateException e) {
			e.printStackTrace();
			System.out.println("Eccezione specifica di Hibernate");
		}catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }

		
	}

	@Override
	public Studente findById(int id) {
		 try (Session session = HibernateUtil.getSessionFactory().openSession()) {
		        return session.find(Studente.class, id);
		    }
		 
		 
	}

	@Override
	public List<Studente> findAll() {
	    try (Session session = HibernateUtil.getSessionFactory().openSession()) {

	        return session.createQuery(
	        		"select distinct s from Studente s left join fetch s.corsi",
	                Studente.class).list();
	    }
	}

	@Override
	public void update(Studente studente) {
		Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.merge(studente);
            tx.commit();
            System.out.println("Modificato studente");
        } catch (HibernateException e) {
			e.printStackTrace();
			System.out.println("Eccezione specifica di Hibernate");
		} catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
		
	}

	@Override
	public void delete(int id) {
	    Transaction tx = null;

	    try (Session session = HibernateUtil.getSessionFactory().openSession()) {
	        tx = session.beginTransaction();

	        Studente studente = session.find(Studente.class, id);

	        if (studente != null) {
	            session.remove(studente);
	        }

	        tx.commit();
	        System.out.println("Persona cancellata");

	    } catch (HibernateException e) {
			e.printStackTrace();
			System.out.println("Eccezione specifica di Hibernate");
		} catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }

		
	}

}
