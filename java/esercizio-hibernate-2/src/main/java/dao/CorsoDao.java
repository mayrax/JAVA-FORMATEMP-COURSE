package dao;

import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;

import util.HibernateUtil;
import entity.Corso;

public class CorsoDao implements InterfacciaDao<Corso>{

	@Override
	public void save(Corso corso) {
		Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.persist(corso);
            tx.commit();
            System.out.println("Aggiunto corso");
        }catch (HibernateException e) {
			e.printStackTrace();
			System.out.println("Eccezione specifica di Hibernate");
		}catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }

		
	}

	@Override
	public Corso findById(int id) {
		 try (Session session = HibernateUtil.getSessionFactory().openSession()) {
		        return session.find(Corso.class, id);
		    }
		 
	}

	@Override
	public List<Corso> findAll() {
	    try (Session session = HibernateUtil.getSessionFactory().openSession()) {

	        return session.createQuery(
	        		"FROM Corso",
	                Corso.class).list();
	    }
	}

	@Override
	public void update(Corso corso) {
		Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.merge(corso);
            tx.commit();
            System.out.println("Modificato corso");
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

	        Corso corso = session.find(Corso.class, id);

	        if (corso != null) {
	            session.remove(corso);
	        }

	        tx.commit();
	        System.out.println("corso cancellato");

	    } catch (HibernateException e) {
			e.printStackTrace();
			System.out.println("Eccezione specifica di Hibernate");
		} catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
		
	}

}
