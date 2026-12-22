package dao;

import java.util.List;

import org.hibernate.Session;

import entity.Partecipante;
import org.hibernate.Transaction;
import util.HibernateUtil;

public class PartecipanteDao implements InterfacciaDao<Partecipante>{

	@Override
	public void save(Partecipante Entity) {
		Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.persist(Entity);
            tx.commit();
            System.out.println("Aggiunto partecipante");
		}catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
		
	}

	@Override
	public List<Partecipante> findAll() {
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {

	        return session.createQuery(
	        		"select from Partecipante", Partecipante.class).list();
	    }
	}

}
