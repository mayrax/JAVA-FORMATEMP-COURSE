package net.bcsoft.arturo.repository;

import java.util.List;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import net.bcsoft.arturo.dao.PremioDao;
import net.bcsoft.arturo.model.Premio;

@Repository
@Transactional
public class PremioDaoImpl implements PremioDao {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public Premio save(Premio premio) {
        if (premio.getId() == 0) {
            entityManager.persist(premio);
            return premio;
        }
        return entityManager.merge(premio);
    }

    @Override
    public Premio findById(int id) {
        return entityManager.find(Premio.class, id);
    }

    @Override
    public List<Premio> findAll() {
        return entityManager.createQuery("select p from Premio p", Premio.class).getResultList();
    }

    @Override
    public void deleteById(int id) {
        Premio premio = findById(id);
        if (premio != null) {
            entityManager.remove(premio);
        }
    }
}