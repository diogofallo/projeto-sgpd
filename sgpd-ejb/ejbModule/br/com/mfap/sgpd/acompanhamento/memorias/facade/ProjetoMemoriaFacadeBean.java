package br.com.mfap.sgpd.acompanhamento.memorias.facade;

import java.util.ArrayList;
import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;
import org.jboss.seam.Component;

import br.com.mfap.sgpd.cadastro.ciclo.facade.CicloFacade;
import br.com.mfap.sgpd.cadastro.ciclo.memoria.model.CategoriaMemoria;
import br.com.mfap.sgpd.cadastro.ciclo.memoria.model.TipoMemoria;
import br.com.mfap.sgpd.cadastro.ciclo.model.Ciclo;
import br.com.mfap.sgpd.acompanhamento.memorias.model.ProjetoMemoria;
import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;
import br.com.mfap.sgpd.template.GenericFacadeBean;

@Stateless
public class ProjetoMemoriaFacadeBean extends GenericFacadeBean<ProjetoMemoria> implements ProjetoMemoriaFacade{

	public ProjetoMemoriaFacadeBean() {
		super(ProjetoMemoria.class);
	}

	@Override
	protected EntityManager getEM() {
		return (EntityManager) Component.getInstance("em");
	}
	
	public List<ProjetoMemoria> findByProjetoTituloTipoCategoria(PrjProjeto prjProjeto, String titulo, TipoMemoria tipoMemoria, CategoriaMemoria categotiaMemoria ) {
		Session session = (Session) this.getEM().getDelegate();
		Criteria criteria = session.createCriteria(ProjetoMemoria.class);
		
		if(titulo != null && ! titulo.equals("")) 
			criteria.add(Restrictions.ilike("titulo", titulo + "%"));
		
		if(tipoMemoria != null) 
			criteria.createAlias("categoriaMemoria", "catMem")
					.add(Restrictions.eq("catMem.tipoMemoria", tipoMemoria));
		
		if(categotiaMemoria != null) 
			criteria.add(Restrictions.eq("categoriaMemoria", categotiaMemoria));
		
		if(prjProjeto != null) 
			criteria.add(Restrictions.eq("prjProjeto", prjProjeto));

		criteria.addOrder(Order.asc("data"));
		
		return criteria.list();
	}

	public List<TipoMemoria> getAllTipoMemoria(){
		Session session = (Session) this.getEM().getDelegate();
		Criteria criteria = session.createCriteria(TipoMemoria.class);
							
		return criteria.list();
	}
	
	public List<CategoriaMemoria> getCategoriaMemoria(TipoMemoria tipoMemoria){
		Session session = (Session) this.getEM().getDelegate();
		Criteria criteria = session.createCriteria(CategoriaMemoria.class);
				
		if(tipoMemoria != null){ 
			criteria.add(Restrictions.eq("tipoMemoria", tipoMemoria));
			criteria.addOrder(Order.asc("descricao"));			
			return criteria.list();
		}
		else {
			return new ArrayList();
		}
	}
}
