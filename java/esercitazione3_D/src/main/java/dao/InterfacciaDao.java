package dao;

import java.util.List;

public interface InterfacciaDao<T> {
	void save(T Entity);
	List<T> findAll(); 
}
