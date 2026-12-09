package br.com.mfap.sgpd.cadastro.ciclo.facade;

import java.sql.Date;
import java.util.Calendar;
import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;
import org.jboss.seam.Component;

import br.com.mfap.sgpd.cadastro.ciclo.memoria.model.CategoriaMemoria;
import br.com.mfap.sgpd.cadastro.ciclo.memoria.model.TipoMemoria;
import br.com.mfap.sgpd.cadastro.ciclo.model.Ciclo;
import br.com.mfap.sgpd.cadastro.ciclo.model.CoordenadorCiclo;
import br.com.mfap.sgpd.template.GenericFacadeBean;

@Stateless 
public class CicloFacadeBean extends GenericFacadeBean<Ciclo> implements CicloFacade {
	public CicloFacadeBean() {
		super(Ciclo.class);
	}
	
	protected EntityManager getEM() {
		return (EntityManager) Component.getInstance("em");
	}
	
	public List<Ciclo> findBySigla(String sigla) {
		Session session = (Session) this.getEM().getDelegate();
		Criteria criteria = session.createCriteria(Ciclo.class);
		
		if(sigla != null && ! sigla.equals("")) 
			criteria.add(Restrictions.ilike("sigla", sigla + "%"));
		
		criteria.addOrder(Order.asc("dataBase"));
		
		return criteria.list();
	}
	
	public List<TipoMemoria> findTipoMemoriaAll() {
		return this.getEM().createQuery("SELECT t FROM TipoMemoria t ORDER BY t.id")
			.getResultList();
	}
	
	public TipoMemoria findTipoMemoriaByPk(Integer id) {
		return (TipoMemoria) this.getEM().find(TipoMemoria.class, id);
	}
	
	public List<CategoriaMemoria> findCategodiraMemoriaAll() {
		return this.getEM().createQuery("SELECT c FROM CategoriaMemoria c ORDER BY c.descricao")
			.getResultList();
	}
	
	public List<CategoriaMemoria> findCategodiraMemoriaByTipo(TipoMemoria tipoMemoria) {
		return this.getEM().createQuery("" +
			"SELECT c FROM CategoriaMemoria c " +
			"WHERE c.tipoMemoria = :tipoMemoria " +
			"ORDER BY c.descricao")
			.setParameter("tipoMemoria", tipoMemoria)	
			.getResultList();
	}

	public boolean isSiglaDisponivel(String siglaCiclo) {
		List result = findBySigla(siglaCiclo);
		return !(result == null || result.size() == 0);
	}
	
	public Number countByDate(Date date) {
		Date dataInicio;
		Date dataFim;
		
		Calendar c = Calendar.getInstance();
		c.setTime(date);
		c.set(Calendar.DAY_OF_MONTH, 1);
		c.set(Calendar.MONTH, 0);
		
		dataInicio = new Date(c.getTimeInMillis()); 
		
		c.add(Calendar.YEAR, 1);
		dataFim = new Date(c.getTimeInMillis());
		
		return (Number) this.getEM().createQuery("SELECT COUNT(*) FROM Ciclo c WHERE c.dataBase >= :dataInicio AND c.dataBase < :dataFim")
			.setParameter("dataInicio", dataInicio)
			.setParameter("dataFim", dataFim)
			.getSingleResult();
	}
	
	public void update(Ciclo bean) throws Exception {
		/*List<CoordenadorCiclo> l = em.createQuery("SELECT c FROM CoordenadorCiclo c WHERE c.ciclo = :ciclo")
			.setParameter("ciclo", bean)
			.getResultList();
		
		if(l != null && l.size() > 0) {
			for(CoordenadorCiclo c : l) {
				em.remove(em.find(CoordenadorCiclo.class, c.getId()));
			}
			
			em.flush();
		}*/
		
		for(CoordenadorCiclo c : bean.getCoordenadorCicloList()) {
			if(c.getId() == null)
				this.getEM().persist(c);
			else
				this.getEM().merge(c);
		}
		
		super.update(bean);
	}
	
	public void destroy() { }
}
