package br.com.mfap.sgpd.idioma.facade;

import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.jboss.seam.annotations.Name;

import br.com.mfap.sgpd.idioma.model.Idioma;

@Stateless @Name("idiomaAction")
public class IdiomaActionBean implements IdiomaAction {
	@PersistenceContext
	private EntityManager em;
	
	public List<Idioma> getAll() {
		
		return (List<Idioma>) em.createQuery("SELECT i FROM Idioma i").getResultList();
	}
}
