package net.bcsoft.arturo.service;

import java.util.List;

// metodi da fornire alle classi service
public interface InterfacciaService <T>{
	T getById(int id);
	
	void save(T Object);
	
	List<T> getAll();
	
	void deleteById(int id);

}
