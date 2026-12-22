package dao;

import java.util.List;

public interface InterfacciaDao<T> {
    void save(T entity);          // CREATE
    T findById(int id);           // READ (uno)
    List<T> findAll();            // READ (tutti)
    void update(T entity);        // UPDATE
    void delete(int id);          // DELETE
}
