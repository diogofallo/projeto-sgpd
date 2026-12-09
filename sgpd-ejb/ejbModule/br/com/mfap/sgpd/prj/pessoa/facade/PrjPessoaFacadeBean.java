package br.com.mfap.sgpd.prj.pessoa.facade;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;

import org.jboss.seam.Component;

import br.com.mfap.sgpd.prj.pessoa.model.PrjPessoa;
import br.com.mfap.sgpd.template.GenericFacadeBean;

@Stateless
public class PrjPessoaFacadeBean extends GenericFacadeBean<PrjPessoa> implements PrjPessoaFacade {
	public PrjPessoaFacadeBean() {
		super(PrjPessoa.class);
	}
	
	protected EntityManager getEM() {
		return (EntityManager) Component.getInstance("em");
	}
}
