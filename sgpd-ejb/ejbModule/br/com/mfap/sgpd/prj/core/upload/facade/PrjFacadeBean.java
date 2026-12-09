package br.com.mfap.sgpd.prj.core.upload.facade;

import java.sql.Timestamp;
import java.util.Date;
import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.hibernate.CacheMode;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Restrictions;

import br.com.mfap.sgpd.prj.core.PrjLoader;
import br.com.mfap.sgpd.prj.entidade.model.PrjEntidade;
import br.com.mfap.sgpd.prj.entidade.model.PrjProjetoEntidade;
import br.com.mfap.sgpd.prj.participante.model.PrjProjetoParticipante;
import br.com.mfap.sgpd.prj.pessoa.model.PrjPessoa;
import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;

@Stateless
public class PrjFacadeBean implements PrjFacade {
	@PersistenceContext
	private EntityManager em;

	public List<PrjProjeto> findByNome(String nome) {
		Session session = (Session) em.getDelegate();
		Criteria criteria = session.createCriteria(PrjProjeto.class);
		
		criteria.add(Restrictions.ilike("nome", nome));
		criteria.setResultTransformer(Criteria.DISTINCT_ROOT_ENTITY);
		return criteria.list();
	}
	
	public void process(String nome, byte[] data) {
		try {
			PrjProjeto projeto = new PrjProjeto();
			new PrjLoader(data).load(projeto);
			
			//Tratamento manual das entidades
			for(PrjProjetoEntidade pe : projeto.getProjetoEntidadeList()) {
				try {
					PrjEntidade ent = em.find(PrjEntidade.class, pe.getEntidade().getId());
					if(ent == null) {
						em.persist(pe.getEntidade());
					} else {
						if (pe.getEntidade().getNumeroAneel() == null)
							pe.getEntidade().setNumeroAneel(ent.getNumeroAneel());
						em.merge(pe.getEntidade());
					}
				} catch(Exception e) {
					e.printStackTrace();
				}
			}
			em.flush();
			//Fim tratamento entidades
			
			//Tratamento manual das pessoas
			for(PrjProjetoParticipante pp : projeto.getProjetoParticipanteList()) {
				try {
					if(pp.getPessoa() != null) {
						PrjPessoa pessoa = em.find(PrjPessoa.class, pp.getPessoa().getId());
						if(pessoa == null) {
							em.persist(pp.getPessoa());
						} else {
							em.merge(pp.getPessoa());
						}
					}
				} catch(Exception e) {
					e.printStackTrace();
				}
			}
			em.flush();
			//Fim tratamento pessoas
			
			projeto.setNome(nome);
			projeto.setDataCriacao(new Timestamp(new Date().getTime()));
			
			em.persist(projeto);
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
}
