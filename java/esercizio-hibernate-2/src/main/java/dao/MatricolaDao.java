package dao;

import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;

import util.HibernateUtil;
import entity.Matricola;

public class MatricolaDao implements InterfacciaDao<Matricola>{

	@Override
	public void save(Matricola matricola) {
		Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.persist(matricola);
            tx.commit();
            System.out.println("Aggiunta matricola");
        }catch (HibernateException e) {
			e.printStackTrace();
			System.out.println("Eccezione specifica di Hibernate");
		}catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }

		
	}

	@Override
	public Matricola findById(int id) {
		 try (Session session = HibernateUtil.getSessionFactory().openSession()) {
		        return session.find(Matricola.class, id);
		    }
		 
	}

	@Override
	public List<Matricola> findAll() {
	    try (Session session = HibernateUtil.getSessionFactory().openSession()) {

	        return session.createQuery(
	        		"FROM Matricola",
	                Matricola.class).list();
	    }
	}

	@Override
	public void update(Matricola matricola) {
		Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.merge(matricola);
            tx.commit();
            System.out.println("Modificata matricola");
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

	        Matricola matricola = session.find(Matricola.class, id);

	        if (matricola != null) {
	            session.remove(matricola);
	        }

	        tx.commit();
	        System.out.println("matricola cancellata");

	    } catch (HibernateException e) {
			e.printStackTrace();
			System.out.println("Eccezione specifica di Hibernate");
		} catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }

		
	}

}
