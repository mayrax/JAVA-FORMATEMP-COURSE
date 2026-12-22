package dao;

import java.util.List;

import org.hibernate.Session;

import entity.GiocoDaTavolo;
import org.hibernate.Transaction;
import util.HibernateUtil;

public class GiocoDaTavoloDao implements InterfacciaDao<GiocoDaTavolo>{

	@Override
	public void save(GiocoDaTavolo Entity) {
		Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.persist(Entity);
            tx.commit();
            System.out.println("Aggiunto gioco da tavolo");
		}catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
		
	}

	@Override
	public List<GiocoDaTavolo> findAll() {
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {

	        return session.createQuery(
	        		"select distinct g from GiocoDaTavolo g left join fetch g.partecipanti", GiocoDaTavolo.class).list();
	    }
	}

}
