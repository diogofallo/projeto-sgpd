package br.com.mfap.sgpd.cadastro.cicloprojeto.action;

import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

import javax.ejb.EJB;
import javax.ejb.Remove;
import javax.ejb.Stateful;

import org.jboss.seam.ScopeType;
import org.jboss.seam.annotations.Begin;
import org.jboss.seam.annotations.Destroy;
import org.jboss.seam.annotations.End;
import org.jboss.seam.annotations.Factory;
import org.jboss.seam.annotations.In;
import org.jboss.seam.annotations.Name;
import org.jboss.seam.annotations.Out;
import org.jboss.seam.annotations.Scope;
import org.jboss.seam.annotations.datamodel.DataModel;
import org.jboss.seam.annotations.datamodel.DataModelSelection;
import org.jboss.seam.core.FacesMessages;

import br.com.mfap.sgpd.cadastro.centrocusto.facade.CentroCustoFacade;
import br.com.mfap.sgpd.cadastro.centrocusto.model.CentroCusto;
import br.com.mfap.sgpd.cadastro.ciclo.model.Ciclo;
import br.com.mfap.sgpd.cadastro.cicloprojeto.model.CicloProjeto;
import br.com.mfap.sgpd.cadastro.ordem.facade.OrdemFacade;
import br.com.mfap.sgpd.cadastro.ordem.model.Ordem;
import br.com.mfap.sgpd.prj.cronogramafisico.facade.PrjCicloProjetoFacade;
import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjCicloProjeto;
import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;
import br.com.mfap.sgpd.util.ComparatorFactory;

@Stateful @Name("cicloProjeto") @Scope(ScopeType.CONVERSATION)
public class CicloProjetoActionBean implements CicloProjetoAction{
	@EJB
	private PrjCicloProjetoFacade prjCicloProjetoFacade;
	
	@EJB
	private OrdemFacade ordemFacade;
	
	@EJB
	private CentroCustoFacade centroCustoFacade;
	
	@DataModel("prjCicloProjetoResultList")
	private List<PrjCicloProjeto> resultList;
	
	@Out(required=false, scope=ScopeType.CONVERSATION, value="prjCicloProjetoSelected")
	@DataModelSelection("prjCicloProjetoResultList")
	private PrjCicloProjeto selected;
	
	@In
	private FacesMessages facesMessages;

	@In(required=false, scope=ScopeType.SESSION, value="prj.ativo")
	private PrjProjeto ativo;
	
	private HashMap hmFilter;
	private boolean editable;
	private List<Ciclo> listCiclos;
	
	private List<Ordem> odiList;
	private List<Ordem> odsList;
	
	private List<CentroCusto> cciList;
	private List<CentroCusto> ccdList;
	
	public CicloProjetoActionBean(){
		super();
		this.hmFilter = new HashMap();
		this.editable = true;
	}
	
	public List<Ordem> getOdiList() {
		if(odiList == null) {
			odiList = ordemFacade.findInvestimento();
		}
		return odiList;
	}

	public List<Ordem> getOdsList() {
		if(odsList == null) {
			odsList = ordemFacade.findDespesa();
		}
		return odsList;
	}

	public List<CentroCusto> getCciList() {
		if(cciList == null) {
			cciList = centroCustoFacade.findInvestimento();
		}
		return cciList;
	}

	public List<CentroCusto> getCcdList() {
		if(ccdList == null) {
			ccdList = centroCustoFacade.findDespesa();
		}
		return ccdList;
	}

	public String add() {
		this.selected = new PrjCicloProjeto();		
		this.editable = true;
		
		return "cad-cicloprojeto-edit";
	}

	public String cancel() {
		
		if(this.selected.getCicloProjeto()!=null && this.selected.getCicloProjeto().getId()==null){
			this.selected.getCicloProjeto().setCiclo(null);
		}
		
		return "cad-cicloprojeto-find";
	}
	
	@End
	public String delete() throws Exception {
		this.prjCicloProjetoFacade.deleteCicloProjeto(this.selected.getCicloProjeto());
		this.selected.setCicloProjeto(null);		
		facesMessages.addFromResourceBundle("default.edit.message.deleted");
		this.clearView();
		
		return "cad-cicloprojeto-find";
	}
	
	private void clearView(){
		
	}

	@Destroy @Remove
	public void destroy() {
	}

	public String edit() {
		this.editable = true;
		
		this.listCiclos = this.prjCicloProjetoFacade.getCicloProjetoNotInCicloProjeto(this.selected);
		
		if(this.selected.getCicloProjeto()!=null && this.selected.getCicloProjeto().getId()==null){
			if(this.listCiclos.size()!=0)
				this.selected.getCicloProjeto().setCiclo(this.listCiclos.get(0));
		}		
		else if(this.selected.getCicloProjeto()==null){
			CicloProjeto cicloProjeto = new CicloProjeto();
			cicloProjeto.setPrjCicloProjeto(this.selected);
			
			if(this.listCiclos.size()!=0)
				cicloProjeto.setCiclo(this.listCiclos.get(0));
			
			this.selected.setCicloProjeto(cicloProjeto);
		}
		else
		{
			if(!this.listCiclos.contains(this.selected.getCicloProjeto().getCiclo()))
				this.listCiclos.add(this.selected.getCicloProjeto().getCiclo());
		}
		
		Collections.sort(this.listCiclos, ComparatorFactory.ciclo()); 
		
		return "cad-cicloprojeto-edit";
	}
	
	@Begin(join=true)
	@Factory("prjCicloProjetoResultList")
	public void find() {
		if(ativo != null){
			this.resultList = ativo.getCicloList();
			this.selected = null;
		}
	}

	public HashMap getHmFilter() {
		return this.hmFilter;
	}

	public boolean isEditable() {
		return this.editable;
	}

	public String save() throws Exception {

		HashMap hmDados = new HashMap();
		TreeSet set = new TreeSet();
		Iterator it = this.resultList.iterator();
		PrjCicloProjeto prjCicloProjeto;
		boolean continua = true;
		
		while(it.hasNext()){
			prjCicloProjeto = (PrjCicloProjeto)it.next();
			
			if(prjCicloProjeto.getAno()!=null && prjCicloProjeto.getCicloProjeto()!=null && prjCicloProjeto.getCicloProjeto().getCiclo()!=null){
				set.add(prjCicloProjeto.getAno());
				hmDados.put(prjCicloProjeto.getAno(),prjCicloProjeto.getCicloProjeto().getCiclo().getDataBase());
			}
		}
		
		it = set.iterator();
		while(it.hasNext()){
			Integer date = (Integer)it.next();
			
			if(it.hasNext())
				if(((Date)hmDados.get(it.next())).getTime() < ((Date)hmDados.get(date)).getTime()){
					facesMessages.add("A sequencia ascendente de anos nao possui ascendencia na data base do ciclo."); 
					continua = false;
					this.selected.setCicloProjeto(null);
					break;
				}
		}
		
		if (continua)
			if(selected.getCicloProjeto().getId() == null) {
				prjCicloProjetoFacade.insertCicloProjeto(this.selected.getCicloProjeto());
				facesMessages.addFromResourceBundle("default.edit.message.inserted");			
			} else {
				prjCicloProjetoFacade.updateCicloProjeto(this.selected.getCicloProjeto());
				facesMessages.addFromResourceBundle("default.edit.message.edited");
			}
				
		this.clearView();
		return "cad-cicloprojeto-find";
	}

	public void select() {
	}

	public void setEditable(boolean editable) {
		this.editable = editable;
	}

	public void setHmFilter(HashMap hmFilter) {
		this.hmFilter = hmFilter;
	}

	public String view() {
		this.editable = false;
		return "cad-cicloprojeto-edit";
	}
	
	public List<Ciclo> getListCiclos() {
		return listCiclos;
	}

	public void setListCiclos(List<Ciclo> listCiclos) {
		this.listCiclos = listCiclos;
	}
}
