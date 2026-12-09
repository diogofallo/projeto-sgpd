package br.com.mfap.sgpd.prj.area.facade;

import java.util.List;

import javax.ejb.Stateful;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.PersistenceContextType;

import br.com.mfap.sgpd.prj.area.model.PrjArea;

@Stateful
public class PrjAreaFacadeBean implements PrjAreaFacade {
	@PersistenceContext(type=PersistenceContextType.EXTENDED)
	private EntityManager em;
	
	public List<PrjArea> findAreasPai() {
		return em.createQuery("SELECT a FROM PrjArea a WHERE areaPai IS NULL")
			.getResultList();
	}
}
