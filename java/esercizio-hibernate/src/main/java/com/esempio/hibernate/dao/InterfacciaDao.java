package com.esempio.hibernate.dao;

import java.util.List;

public interface InterfacciaDao<T> {
    void insert(T t);          // Create
    List<T> findAll();         // Read (tutti)
    T findById(int id);        // Read (uno)
    void update(T t);          // Update
    void delete(int id);       // Delete
}