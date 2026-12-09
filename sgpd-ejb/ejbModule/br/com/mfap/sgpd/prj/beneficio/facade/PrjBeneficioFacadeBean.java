package br.com.mfap.sgpd.prj.beneficio.facade;

import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import br.com.mfap.sgpd.prj.beneficio.model.PrjBeneficio;
import br.com.mfap.sgpd.prj.beneficio.model.PrjProjetoBeneficio;
import br.com.mfap.sgpd.prj.beneficio.model.PrjTipoBeneficio;
import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;

@Stateless
public class PrjBeneficioFacadeBean implements PrjBeneficioFacade {
	@PersistenceContext
	private EntityManager em;
	
	public List<PrjTipoBeneficio> findTipoBeneficio() {
		return em.createQuery("SELECT tb FROM PrjTipoBeneficio tb")
			.getResultList();
	}
	
	public List<PrjBeneficio> findBeneficioByTipo(PrjTipoBeneficio tipoBeneficio) {
		return em.createQuery("SELECT b FROM PrjBeneficio b WHERE b.tipoBeneficio = :tipoBeneficio AND complementar = 'N'")
			.setParameter("tipoBeneficio", tipoBeneficio)
			.getResultList();
	}
	
	public List<PrjProjetoBeneficio> findProjetoBeneficio(PrjTipoBeneficio tipoBeneficio, PrjProjeto projeto) {
		return em.createQuery("SELECT pb FROM PrjProjetoBeneficio pb " +
			"WHERE pb.beneficio.tipoBeneficio = :tipoBeneficio AND pb.projeto = :projeto")
			.setParameter("tipoBeneficio", tipoBeneficio)
			.setParameter("projeto", projeto)
			.getResultList();
	}

	public PrjProjetoBeneficio findProjetoBeneficio(PrjBeneficio beneficio, PrjProjeto projeto) {
		return (PrjProjetoBeneficio) em.createQuery("SELECT pb FROM PrjProjetoBeneficio pb " +
			"WHERE pb.beneficio = :beneficio AND pb.projeto = :projeto")
			.setParameter("beneficio", beneficio)
			.setParameter("projeto", projeto)
			.getSingleResult();
	}
}
