package br.com.mfap.sgpd.prj.municipio.facade;

import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import br.com.mfap.sgpd.prj.municipio.model.PrjMunicipio;
import br.com.mfap.sgpd.prj.municipio.model.PrjPais;
import br.com.mfap.sgpd.prj.municipio.model.PrjUf;

@Stateless
public class PrjMunicipioFacadeBean implements PrjMunicipioFacade {
	@PersistenceContext
	private EntityManager em;
	
	public PrjMunicipioFacadeBean() { }
	
	public List<PrjMunicipio> getMunicipioList() {
		return em.createQuery("SELECT m FROM PrjMunicipio m ORDER BY m.nome")
			.getResultList();
	}
	
	public List<PrjUf> getUfList() {
		return em.createQuery("SELECT u FROM PrjUf u ORDER BY u.nome")
			.getResultList();
	}

	public List<PrjPais> getPaisList() {
		return em.createQuery("SELECT p FROM PrjPais p ORDER BY p.nome")
			.getResultList();
	}
}
