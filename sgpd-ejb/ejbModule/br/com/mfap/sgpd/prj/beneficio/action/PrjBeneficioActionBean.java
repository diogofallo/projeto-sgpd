package br.com.mfap.sgpd.prj.beneficio.action;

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

import br.com.mfap.sgpd.prj.beneficio.facade.PrjBeneficioFacade;
import br.com.mfap.sgpd.prj.beneficio.model.PrjBeneficio;
import br.com.mfap.sgpd.prj.beneficio.model.PrjProjetoBeneficio;
import br.com.mfap.sgpd.prj.beneficio.model.PrjTipoBeneficio;
import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;

@Stateful @Scope(ScopeType.SESSION) @Name("prj.beneficioAction")
public class PrjBeneficioActionBean implements PrjBeneficioAction {
	@EJB
	private PrjBeneficioFacade facade;
	
	@In(required=false, scope=ScopeType.SESSION, value="prj.ativo")
	private PrjProjeto projeto;
	
	private List<PrjTipoBeneficio> tipoBeneficioList;
	private HashMap<Integer, List<PrjBeneficio>> hmBeneficio;
	private HashMap<Integer, Boolean> hmPertence;
	private HashMap<Integer, String> hmComplemento;
	private HashMap<Integer, Integer> hmQuantidade;
	
	public PrjBeneficioActionBean() { }
	
	public List<PrjTipoBeneficio> getTipoBeneficioList() {
		if(tipoBeneficioList == null || tipoBeneficioList.size() == 0) {
			tipoBeneficioList = facade.findTipoBeneficio();
			hmBeneficio = new HashMap<Integer, List<PrjBeneficio>>();
			hmComplemento = new HashMap<Integer, String>();
			hmQuantidade = new HashMap<Integer, Integer>();
			
			for(PrjTipoBeneficio tb : tipoBeneficioList) {
				hmBeneficio.put(tb.getId(), facade.findBeneficioByTipo(tb));
				try {
					for(PrjProjetoBeneficio pb : facade.findProjetoBeneficio(tb, projeto)) {
						if(pb.getBeneficio().getComplementar() != null && pb.getBeneficio().getComplementar().equals("S")) {
							hmComplemento.put(pb.getBeneficio().getTipoBeneficio().getId(), pb.getComplemento());
						} else {
							hmQuantidade.put(pb.getBeneficio().getId(), pb.getQuantidadeBeneficio());
						}
					}					
				} catch(Exception e) {
					e.printStackTrace();
				}
			}
			
		}
		
		return tipoBeneficioList;
	}
	
	public HashMap<Integer, List<PrjBeneficio>> getHmBeneficio() {
		return hmBeneficio;
	}
	
	public HashMap<Integer, Boolean> getHmPertence() {
		if(hmPertence == null || hmPertence.size() == 0) {
			hmPertence = new HashMap<Integer, Boolean>();
		
			if(projeto != null) {
				for(PrjProjetoBeneficio pb : projeto.getProjetoBeneficioList()) {
					hmPertence.put(pb.getBeneficio().getId(), Boolean.TRUE);
				}
			}
		}
		
		return hmPertence;
	}
	
	public HashMap<Integer, String> getHmComplemento() {
		return hmComplemento;
	}
	
	public HashMap<Integer, Integer> getHmQuantidade() {
		return hmQuantidade;
	}

	@Destroy @Remove
	public void destroy() { }
}
