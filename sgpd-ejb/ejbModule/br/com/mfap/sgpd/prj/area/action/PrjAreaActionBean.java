package br.com.mfap.sgpd.prj.area.action;

import java.util.HashMap;
import java.util.List;

import javax.ejb.EJB;
import javax.ejb.Remove;
import javax.ejb.Stateful;

import org.jboss.seam.ScopeType;
import org.jboss.seam.annotations.Destroy;
import org.jboss.seam.annotations.In;
import org.jboss.seam.annotations.Name;
import org.jboss.seam.annotations.Scope;

import br.com.mfap.sgpd.prj.area.facade.PrjAreaFacade;
import br.com.mfap.sgpd.prj.area.model.PrjArea;
import br.com.mfap.sgpd.prj.area.model.PrjProjetoArea;
import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;

@Stateful @Scope(ScopeType.SESSION) @Name("prj.areaAction")
public class PrjAreaActionBean implements PrjAreaAction {
	@EJB
	private PrjAreaFacade facade;
	
	@In(required=false, scope=ScopeType.SESSION, value="prj.ativo")
	private PrjProjeto projetoAtivo;
	
	private List<PrjArea> roots;
	private HashMap<Integer, Boolean> hmExiste;
	private HashMap<Integer, Boolean> hmPredominante;
	
	public List<PrjArea> getRoots() {
		if(roots == null) {
			roots = facade.findAreasPai();
			hmExiste = new HashMap<Integer, Boolean>();
			hmPredominante = new HashMap<Integer, Boolean>();
		}
		
		return roots;
	}
	
	private void reprocessHM() {
		hmExiste = new HashMap<Integer, Boolean>();
		hmPredominante = new HashMap<Integer, Boolean>();
		
		if(projetoAtivo != null) {
			for(PrjProjetoArea a : projetoAtivo.getProjetoAreaList()) {
				recursiveAdd(a.getArea());
				hmPredominante.put(a.getArea().getId(), (a.getPredominante() != null&& a.getPredominante().equals("S")));
			}
		}
	}
	
	private void recursiveAdd(PrjArea area) {
		if(area.getAreaPai() != null) {
			recursiveAdd(area.getAreaPai());
		}
		
		hmExiste.put(area.getId(), Boolean.TRUE);
	}
	
	public HashMap<Integer, Boolean> getHmExiste() {
		if(hmExiste == null || hmExiste.size() == 0)
			reprocessHM();
		
		return hmExiste;
	}
	
	public HashMap<Integer, Boolean> getHmPredominante() {
		if(hmPredominante == null || hmPredominante.size() == 0)
			reprocessHM();
		
		return hmPredominante;
	}
	
	public void reset() {
		hmExiste = null;
		hmPredominante = null;
	}
	
	@Destroy @Remove
	public void destroy() { }
}
