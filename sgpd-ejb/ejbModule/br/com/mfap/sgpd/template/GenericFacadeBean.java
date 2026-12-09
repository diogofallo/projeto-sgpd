package br.com.mfap.sgpd.template;

import java.util.List;

import javax.persistence.EntityManager;

import org.jboss.seam.Component;

import br.com.mfap.sgpd.exception.ExceptionHandler;

public abstract class GenericFacadeBean<T> implements GenericFacade<T> {
	private Class<T> clazz;
	
	public GenericFacadeBean(Class<T> clazz) {
		this.clazz = clazz;
	}
	
	protected abstract EntityManager getEM();
	
	public T findByPk(Object pk) {
		return this.getEM().getReference(clazz, pk);
	}

	public List<T> findAll() {
		return this.getEM().createQuery("SELECT o FROM " + clazz.getSimpleName() + " o").getResultList();
	}

	public void insert(T bean) throws Exception {
		try {
			this.getEM().persist(bean);
			this.getEM().flush();
		} catch (Exception e) {
			ExceptionHandler handler = (ExceptionHandler) Component.getInstance("exceptionHandler");
			throw handler.handle(e, ExceptionHandler.Event.INSERT);
		}
	}

	public void update(T bean) throws Exception {
		try {
			bean = this.getEM().merge(bean);
			this.getEM().flush();
		} catch (Exception e) {
			ExceptionHandler handler = (ExceptionHandler) Component.getInstance("exceptionHandler");
			throw handler.handle(e, ExceptionHandler.Event.UPDATE);
		}
	}

	public void delete(T bean) throws Exception {
		try {
			bean = this.getEM().merge(bean);
			this.getEM().remove(bean);
			this.getEM().flush();
		} catch (Exception e) {
			ExceptionHandler handler = (ExceptionHandler) Component.getInstance("exceptionHandler");
			throw handler.handle(e, ExceptionHandler.Event.DELETE);
		}
	}
	
	public void refresh(T bean)throws Exception {
		try {
			this.getEM().refresh(bean);
		} catch (Exception e) {
			ExceptionHandler handler = (ExceptionHandler) Component.getInstance("exceptionHandler");
			throw handler.handle(e, ExceptionHandler.Event.INSERT);
		}
	}
}
