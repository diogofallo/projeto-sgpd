package br.com.mfap.sgpd.cadastro.grupoprojeto.facade;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Criterion;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Projection;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.jboss.seam.Component;

import br.com.mfap.sgpd.cadastro.categorialink.model.CategoriaLink;
import br.com.mfap.sgpd.cadastro.grupoprojeto.model.Projeto;
import br.com.mfap.sgpd.cadastro.grupoprojeto.model.ProjetoPrjProjeto;
import br.com.mfap.sgpd.grupo.model.Grupo;
import br.com.mfap.sgpd.grupopermissao.model.GrupoPermissao;
import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;
import br.com.mfap.sgpd.template.GenericFacadeBean;
import br.com.mfap.sgpd.util.ListOrganizer;

@Stateless
public class ProjetoFacadeBean extends GenericFacadeBean<Projeto> implements ProjetoFacade {
	
	public ProjetoFacadeBean() {
		super(Projeto.class);
	}

	@Override
	protected EntityManager getEM() {		
		return (EntityManager)Component.getInstance("em");
	}
	
	public void save(Projeto projeto, List<PrjProjeto> beforePrjProjetoList, List<PrjProjeto> afterPrjProjetoList){
				
		try
		{
			if(projeto.getId()==null)
				this.insert(projeto);
			else
				this.update(projeto);
		
		} catch(Exception e) { e.printStackTrace(); }
		
		try {
			List listRemove = ListOrganizer.markedRemove(beforePrjProjetoList, afterPrjProjetoList);
			
			if(listRemove!=null && listRemove.size()!=0){
				Query q = this.getEM().createQuery("SELECT gp FROM ProjetoPrjProjeto gp WHERE gp.projeto = :projeto and gp.prjProjeto in (:listPrjProjeto)");
				q.setParameter("projeto", projeto);
				q.setParameter("listPrjProjeto", listRemove);
				
				List l = q.getResultList();
				
				for(Object o : l) {
					this.getEM().remove(o);
				}		
			}
		} catch(Exception e) { e.printStackTrace(); }
		
		try
		{
			List<PrjProjeto> l = ListOrganizer.markedAdd(beforePrjProjetoList, afterPrjProjetoList);
			for(PrjProjeto prjProjeto : l) {
				ProjetoPrjProjeto ppp = new ProjetoPrjProjeto();
				ppp.setProjeto(projeto);
				ppp.setPrjProjeto(prjProjeto);			
				this.getEM().persist(ppp);
			}
		} catch(Exception e) { e.printStackTrace(); }
		
		this.getEM().flush();
		
		//this.getEM().(projeto);
	}
	
	public Boolean TemOutro(Projeto grupo) {
		Session session = (Session)this.getEM().getDelegate();
		Criteria criteria = session.createCriteria(Projeto.class);
		
		if(grupo.getTitulo() != null && !grupo.getTitulo().equals(""))
			criteria.add(Restrictions.ilike("titulo", "%" + grupo.getTitulo() + "%"));
		
		if (grupo.getId() != null) criteria.add(Restrictions.ne("id", grupo.getId()));
		if (criteria.list().isEmpty())
			return (false);
		else
			return (true);
	}

	public List<Projeto> findByTituloAndDescricao(String titulo, String descricao){
		Session session = (Session)this.getEM().getDelegate();
		Criteria criteria = session.createCriteria(Projeto.class);
		
		if(titulo != null && !titulo.equals(""))
			criteria.add(Restrictions.ilike("titulo", "%" + titulo + "%"));
		
		if(descricao != null && !descricao.equals(""))
			criteria.add(Restrictions.ilike("descricao", "%" + descricao + "%"));
		
		return (List<Projeto>)criteria.list();
	}
	
	public List<PrjProjeto> findAllPrjProjeto(Projeto p){
		Session session = (Session)this.getEM().getDelegate();
		Criteria criteria = session.createCriteria(PrjProjeto.class);
		
		Query q = this.getEM().createQuery("SELECT ppp.prjProjeto.id FROM ProjetoPrjProjeto ppp WHERE ppp.projeto.id = :projeto");
		q.setParameter("projeto", (p.getId()==null)? -1 : p.getId());
		
		if(q.getResultList().size()!=0){
			Criterion in = Restrictions.in("id", q.getResultList());  
			criteria.add(Restrictions.not(in));
		}
		return (List<PrjProjeto>) criteria.list();
	}
	
	public List<PrjProjeto> findAllPrjProjetoFromGroup(Projeto p){
		Query q = this.getEM().createQuery("SELECT ppp.prjProjeto FROM ProjetoPrjProjeto ppp WHERE ppp.projeto.id = :projeto");
		q.setParameter("projeto", (p.getId()==null)? -1 : p.getId());
	
		return (List<PrjProjeto>) q.getResultList();
	}
}
