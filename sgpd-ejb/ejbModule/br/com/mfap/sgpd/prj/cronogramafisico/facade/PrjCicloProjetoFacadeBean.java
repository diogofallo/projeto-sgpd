package br.com.mfap.sgpd.prj.cronogramafisico.facade;

import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.Query;

import org.jboss.seam.Component;

import br.com.mfap.sgpd.cadastro.ciclo.model.Ciclo;
import br.com.mfap.sgpd.cadastro.cicloprojeto.model.CicloProjeto;
import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjCicloProjeto;
import br.com.mfap.sgpd.template.GenericFacadeBean;

@Stateless
public class PrjCicloProjetoFacadeBean extends GenericFacadeBean<PrjCicloProjeto> implements PrjCicloProjetoFacade {

	public PrjCicloProjetoFacadeBean() {
		super(PrjCicloProjeto.class);
	}

	@Override
	protected EntityManager getEM() {
		return (EntityManager)Component.getInstance("em");
	}
	
	public List<Ciclo> getCicloProjetoNotInCicloProjeto(PrjCicloProjeto prjCicloProjeto){
		Query q = this.getEM().createQuery("select c from Ciclo c where c.id not in (select cp.ciclo.id " +
          "from CicloProjeto cp where cp.prjCicloProjeto.projeto.id = :idPrjProjeto) " +
          "order by dataBase");
		
		q.setParameter("idPrjProjeto", prjCicloProjeto.getProjeto().getId());
		
		List l = q.getResultList();

		return l;
	}
	
	public void insertCicloProjeto(CicloProjeto cicloProjeto){
		this.getEM().persist(cicloProjeto);
	}
	
	public void updateCicloProjeto(CicloProjeto cicloProjeto){
		this.getEM().merge(cicloProjeto);
	}
	
	public void deleteCicloProjeto(CicloProjeto bean) throws Exception {
		bean = this.getEM().merge(bean);
		this.getEM().remove(bean);
	}
}
