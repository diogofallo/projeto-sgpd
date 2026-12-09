package br.com.mfap.sgpd.cadastro.materialapoio.facade;

import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Restrictions;
import org.jboss.seam.Component;

import br.com.mfap.sgpd.cadastro.materialapoio.model.MaterialApoio;
import br.com.mfap.sgpd.template.GenericFacadeBean;

@Stateless
public class MaterialApoioFacadeBean extends GenericFacadeBean<MaterialApoio> implements MaterialApoioFacade {
	public MaterialApoioFacadeBean() { 
		super(MaterialApoio.class);
	}
	
	protected EntityManager getEM() {
		return (EntityManager) Component.getInstance("em");
	}
	
	public List<MaterialApoio> findByDescricao(String descricao) {
		Session session = (Session) this.getEM().getDelegate();
		Criteria criteria = session.createCriteria(MaterialApoio.class);
		
		if(descricao != null && ! descricao.equals("")) 
			criteria.add(Restrictions.ilike("descricao", descricao + "%"));
		
		criteria.setResultTransformer(Criteria.DISTINCT_ROOT_ENTITY);
		return criteria.list();
	}
}
