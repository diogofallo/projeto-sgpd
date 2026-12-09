package br.com.mfap.sgpd.lancamento.recursofisico.facade;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;

import org.jboss.seam.Component;

import br.com.mfap.sgpd.template.GenericFacadeBean;
import br.com.mfap.sgpd.prj.recurso.model.PrjProjetoRecurso;

@Stateless
public class RecursoFisicoFacadeBean extends GenericFacadeBean<PrjProjetoRecurso> implements RecursoFisicoFacade {
	public RecursoFisicoFacadeBean() {
		super(PrjProjetoRecurso.class);
	}

	protected EntityManager getEM() {
		return (EntityManager) Component.getInstance("em");
	}
	
}
