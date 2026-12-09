package br.com.mfap.sgpd.acompanhamento.lancamentofisico.action;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;

import javax.ejb.EJB;
import javax.ejb.Remove;
import javax.ejb.Stateful;
import javax.faces.application.FacesMessage;
import javax.persistence.EntityManager;

import org.jboss.seam.Component;
import org.jboss.seam.ScopeType;
import org.jboss.seam.annotations.Begin;
import org.jboss.seam.annotations.Destroy;
import org.jboss.seam.annotations.End;
import org.jboss.seam.annotations.FlushModeType;
import org.jboss.seam.annotations.In;
import org.jboss.seam.annotations.Name;
import org.jboss.seam.annotations.Scope;
import org.jboss.seam.core.FacesMessages;

import br.com.mfap.sgpd.acompanhamento.Mes;
import br.com.mfap.sgpd.acompanhamento.etapaprevista.facade.EtapaPrevistaFacade;
import br.com.mfap.sgpd.cadastro.cicloprojeto.model.CicloProjeto;
import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjCicloProjeto;
import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjCronogramaFisico;
import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjEtapaProjeto;
import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;
 
@Stateful @Name("lancamentoFisico") @Scope(ScopeType.CONVERSATION)
public class LancamentoFisicoActionBean implements LancamentoFisicoAction {
	@EJB
	private EtapaPrevistaFacade facade;
	
	@In
	private FacesMessages facesMessages;
	
	@In(required=false, scope=ScopeType.SESSION, value="prj.ativo")
	private PrjProjeto projeto;
	
	private List<CicloProjeto> cicloProjetoList;
	private CicloProjeto cicloProjeto;
	private List<Mes> mesList;
	private Mes mesSelected;
	
	private HashMap<PrjEtapaProjeto, PrjCronogramaFisico> hmCronogramaFisico;
	
	@Begin(join=true, flushMode=FlushModeType.MANUAL)
	public List<CicloProjeto> getCicloProjetoList() {
		if(cicloProjetoList == null) {
			cicloProjetoList = new ArrayList<CicloProjeto>();
			for(PrjCicloProjeto c : projeto.getCicloList()) {
				cicloProjetoList.add(c.getCicloProjeto());
			}
			
			cicloProjeto = cicloProjetoList.get(0);
		}
		
		return cicloProjetoList;
	}

	public CicloProjeto getCicloProjeto() { return cicloProjeto; }
	public void setCicloProjeto(CicloProjeto cicloProjeto) {
		if(this.cicloProjeto == null || (! this.cicloProjeto.equals(cicloProjeto))) {
			mesList = null;
			mesSelected = null;
			hmCronogramaFisico = null;
		}
		
		this.cicloProjeto = cicloProjeto;
	}
	
	public Mes getMesSelected() { return mesSelected; }
	public void setMesSelected(Mes mesSelected) { this.mesSelected = mesSelected; }

	public List<Mes> getMesList() {
		if(mesList == null) {
			mesList = new ArrayList<Mes>();
			if(cicloProjeto != null) {
				Calendar c = Calendar.getInstance();
				SimpleDateFormat f = new SimpleDateFormat("MMMM/yyyy");
				String fim = f.format(cicloProjeto.getDataFim());
				int i = 0;
				do {
					c.setTime(cicloProjeto.getDataInicio());
					c.add(Calendar.MONTH, i);
					
					mesList.add(new Mes(i + 1, c.getTime(), f.format(c.getTime())));
					
					i++;
				} while(! fim.equals(f.format(c.getTime())));
			} 
		}
		
		return mesList; 
	}
	
	public HashMap<PrjEtapaProjeto, PrjCronogramaFisico> getHmCronogramaFisico() {
		if(hmCronogramaFisico == null) {
			hmCronogramaFisico = new HashMap<PrjEtapaProjeto, PrjCronogramaFisico>();
			
			for(PrjEtapaProjeto etapa : cicloProjeto.getPrjCicloProjeto().getEtapaList()) {
				PrjCronogramaFisico cron = facade.findCronograma(etapa, mesSelected.getNumero());
				if(cron == null) {
					cron = new PrjCronogramaFisico();
					cron.setFlag("SGPD");
					cron.setEtapa(etapa);
					cron.setMes(mesSelected.getNumero());
				}
				
				hmCronogramaFisico.put(etapa, cron);
			}
		}
		
		return hmCronogramaFisico;
	}

	@Remove @Destroy
	public void destroy() { }
	
	public String lancar() throws Exception {
		if(this.cicloProjeto == null || this.mesSelected == null) {
			facesMessages.add(FacesMessage.SEVERITY_ERROR, "Atencão: E necessário escolher um ciclo e um mes antes de prossegui");
			return "";
		} else {
			hmCronogramaFisico = null;
			return "acomp-lanc_fisico-edit";
		}
	}
	
	@End
	public String cancel() throws Exception {
		((EntityManager) Component.getInstance("em")).flush();
		return "acomp-lanc_fisico-find";
	}
	
	@End
	public String save() throws Exception {
		for(PrjEtapaProjeto etapa : this.getHmCronogramaFisico().keySet()) {
			PrjCronogramaFisico c = this.getHmCronogramaFisico().get(etapa);
			if(c.getFlag().equals("SGPD")) {
				if(c.getValorRealizado() != null && c.getValorRealizado() > 0.0) {
					facade.insert(c);
				}
			} else {
				facade.update(c);
			}
		}
		
		facesMessages.add(FacesMessage.SEVERITY_INFO, "Dados alterados com sucesso");
		return cancel();
	}
}
