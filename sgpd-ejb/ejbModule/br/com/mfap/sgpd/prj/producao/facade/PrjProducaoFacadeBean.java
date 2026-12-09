package br.com.mfap.sgpd.prj.producao.facade;

import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import br.com.mfap.sgpd.prj.pesquisa.model.PrjCategoriaPesquisa;
import br.com.mfap.sgpd.prj.producao.model.PrjTipoProduto;

@Stateless
public class PrjProducaoFacadeBean implements PrjProducaoFacade {
	@PersistenceContext
	private EntityManager em;
	
	public List<PrjTipoProduto> findByCategoria(PrjCategoriaPesquisa categoria) {
		return em.createQuery("SELECT tp FROM PrjTipoProduto tp WHERE tp.categoriaPesquisa = :categoria AND tp.complementar = 'N'")
			.setParameter("categoria", categoria)
			.getResultList();
	}
}
