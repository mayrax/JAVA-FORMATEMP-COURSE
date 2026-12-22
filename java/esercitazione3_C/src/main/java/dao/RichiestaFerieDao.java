package dao;

import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;
import entity.RichiestaFerie;
import util.HibernateUtil;

public class RichiestaFerieDao implements InterfacciaDao<RichiestaFerie> {

	@Override
	public void save(RichiestaFerie entity) {
		Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.persist(entity);
            tx.commit();
            System.out.println("Aggiunta richiesta");
        }catch (HibernateException e) {
			e.printStackTrace();
			System.out.println("Eccezione specifica di Hibernate");
		}catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
			
	}

	@Override
	public RichiestaFerie findById(int id) {
		 try (Session session = HibernateUtil.getSessionFactory().openSession()) {
		        return session.find(RichiestaFerie.class, id);
		    }
	}

	@Override
	public List<RichiestaFerie> findAll() {
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {

	        return session.createQuery(
	        		"FROM RichiestaFerie",
	        		RichiestaFerie.class).list();
	    }
	}

	@Override
	public void update(RichiestaFerie entity) {
		Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.merge(entity);
            tx.commit();
            System.out.println("Modificata richiesta ferie");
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

	        RichiestaFerie rf = session.find(RichiestaFerie.class, id);

	        if (rf != null) {
	            session.remove(rf);
	        }

	        tx.commit();
	        System.out.println("richiesta ferie eliminata");

	    } catch (HibernateException e) {
			e.printStackTrace();
			System.out.println("Eccezione specifica di Hibernate");
		} catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
	    
	}
	

}
