package net.bcsoft.arturo.dao;

import java.util.List;

public interface interfacciaDao<T> {

    T save(T entity);

    T findById(int id);

    List<T> findAll();

    void deleteById(int id);
}
