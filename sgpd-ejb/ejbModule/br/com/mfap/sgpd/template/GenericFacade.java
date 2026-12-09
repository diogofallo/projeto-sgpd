package br.com.mfap.sgpd.template;

import java.util.List;

public interface GenericFacade<T> {
	T findByPk(Object pk);
	List<T> findAll();
	
	void insert(T bean) throws Exception;
	void update(T bean) throws Exception;
	void delete(T bean) throws Exception;
	void refresh(T bean)throws Exception;
}
