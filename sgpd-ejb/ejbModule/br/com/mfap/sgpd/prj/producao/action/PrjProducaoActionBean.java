package br.com.mfap.sgpd.prj.producao.action;

import java.util.HashMap;
import java.util.List;

import javax.ejb.EJB;
import javax.ejb.Stateless;

import org.jboss.seam.ScopeType;
import org.jboss.seam.annotations.In;
import org.jboss.seam.annotations.Name;

import br.com.mfap.sgpd.prj.producao.facade.PrjProducaoFacade;
import br.com.mfap.sgpd.prj.producao.model.PrjProjetoProducao;
import br.com.mfap.sgpd.prj.producao.model.PrjTipoProduto;
import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;

@Stateless @Name("prj.producaoAction")
public class PrjProducaoActionBean implements PrjProducaoAction {
	@EJB
	private PrjProducaoFacade facade;
	
	@In(required=false, scope=ScopeType.SESSION, value="prj.ativo")
	private PrjProjeto projeto;
	
	public HashMap<Integer, Boolean> getHmPertence() {
		HashMap<Integer, Boolean> hm = new HashMap<Integer, Boolean>();
		
		if(projeto != null) {
			for(PrjProjetoProducao pp : projeto.getProjetoProducaoList()) {
				hm.put(pp.getTipoProduto().getId(), Boolean.TRUE);
			}
		}
		
		return hm;
	}
	
	public List<PrjTipoProduto> getProjetoProducaoByCategoria() {
		if(projeto != null)
			return facade.findByCategoria(projeto.getCategoriaPesquisa());
		else
			return null;
	}
}
