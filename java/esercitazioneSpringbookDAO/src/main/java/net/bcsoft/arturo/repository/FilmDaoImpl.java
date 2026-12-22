package net.bcsoft.arturo.repository;

import java.util.List;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import net.bcsoft.arturo.dao.FilmDao;
import net.bcsoft.arturo.model.Film;

@Repository
@Transactional
public class FilmDaoImpl implements FilmDao {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public Film save(Film film) {
        if (film.getId() == 0) {
            entityManager.persist(film);   
            return film;
        }
        return entityManager.merge(film); 
    }

    @Override
    public Film findById(int id) {
        return entityManager.find(Film.class, id);
    }

    @Override
    public List<Film> findAll() {
        return entityManager.createQuery("select f from Film f", Film.class).getResultList();
    }

    @Override
    public void deleteById(int id) {
        Film film = findById(id);
        if (film != null) {
            entityManager.remove(film);
        }
    }
}