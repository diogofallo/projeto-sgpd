package br.com.mfap.sgpd.acompanhamento.etapaprevista.action;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;

import javax.ejb.EJB;
import javax.ejb.Remove;
import javax.ejb.Stateful;
import javax.faces.application.FacesMessage;
import javax.faces.event.ActionEvent;

import org.jboss.seam.ScopeType;
import org.jboss.seam.annotations.Begin;
import org.jboss.seam.annotations.Destroy;
import org.jboss.seam.annotations.End;
import org.jboss.seam.annotations.FlushModeType;
import org.jboss.seam.annotations.In;
import org.jboss.seam.annotations.Name;
import org.jboss.seam.annotations.Scope;
import org.jboss.seam.core.Conversation;
import org.jboss.seam.core.FacesMessages;

import br.com.mfap.sgpd.acompanhamento.etapaprevista.facade.EtapaPrevistaFacade;
import br.com.mfap.sgpd.cadastro.cicloprojeto.model.CicloProjeto;
import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjCicloProjeto;
import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjCronogramaFisico;
import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjEtapaProjeto;
import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;
import br.com.mfap.sgpd.util.Utilits;
 
@Stateful @Name("etapaPrevista") @Scope(ScopeType.CONVERSATION)
public class EtapaPrevistaActionBean implements EtapaPrevistaAction {
	@EJB
	private EtapaPrevistaFacade facade;
	
	@In
	private FacesMessages facesMessages;
	
	@In(required=false, scope=ScopeType.SESSION, value="prj.ativo")
	private PrjProjeto projeto;
	
	private List<CicloProjeto> cicloProjetoList;
	private CicloProjeto cicloProjeto;
	
	private HashMap<Byte, String> hmLabelMes;
	private List<HashMap<PrjEtapaProjeto, PrjCronogramaFisico>> hmCronogramaFisicoList;
	
	private PrjEtapaProjeto prjEtapaProjeto;
	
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
			hmCronogramaFisicoList = null;
		}
		prjEtapaProjeto = null;
		this.cicloProjeto = cicloProjeto; 
	}
	
	public HashMap<Byte, String> getHmLabelMes() {
		if(hmLabelMes == null) {
			hmLabelMes = new HashMap<Byte, String>();
			Calendar c = Calendar.getInstance();
			SimpleDateFormat format = new SimpleDateFormat("MM/yyyy");
			
			for(int i=0; i<=11; i++) {
				c.setTime(cicloProjeto.getDataInicio());
				c.add(Calendar.MONTH, i);
				hmLabelMes.put((byte) (i + 1), format.format(c.getTime()));
			}
		}
		
		return hmLabelMes; 
	}
	
	public List<HashMap<PrjEtapaProjeto, PrjCronogramaFisico>> getHmCronogramaFisicoList() {
		if(hmCronogramaFisicoList == null) {
			hmCronogramaFisicoList = new ArrayList<HashMap<PrjEtapaProjeto, PrjCronogramaFisico>>();
			for(int i=1; i<=12; i++) {
				HashMap<PrjEtapaProjeto, PrjCronogramaFisico> hm = new HashMap<PrjEtapaProjeto, PrjCronogramaFisico>();
				for(PrjEtapaProjeto etapa : cicloProjeto.getPrjCicloProjeto().getEtapaList()) {
					PrjCronogramaFisico cron = facade.findCronograma(etapa, i);
					if(cron == null) {
						cron = new PrjCronogramaFisico();
						cron.setFlag("X");
						cron.setMes(i);
					}
					
					hm.put(etapa, cron);
				}
				hmCronogramaFisicoList.add(hm);
			}
			
			// obtendo valores da distribuição automatica
			for(PrjEtapaProjeto etapa : cicloProjeto.getPrjCicloProjeto().getEtapaList()) {
				boolean auto = true;
				int qtde = 0;
				for(HashMap<PrjEtapaProjeto, PrjCronogramaFisico> hm : hmCronogramaFisicoList) {
					for(PrjEtapaProjeto e : hm.keySet()) {
						if(e.equals(etapa)) {
							PrjCronogramaFisico c = hm.get(e);
							if(c.getFlag().equals("PRJ")) {
								if(c.getValorPrevisto() != null) {
									auto = false;
									break;
								}
								qtde++;
							}
						}
					}
					if(! auto) {
						break;
					}
				}
				
				if(auto) {
					BigDecimal valorMes = new BigDecimal(100.0 / qtde);
					valorMes = valorMes.setScale(2, BigDecimal.ROUND_HALF_DOWN);
					
					BigDecimal valorTodosMeses = new BigDecimal(valorMes.doubleValue());
					valorTodosMeses = valorTodosMeses.setScale(2, BigDecimal.ROUND_HALF_DOWN);
					valorTodosMeses = valorTodosMeses.multiply(new BigDecimal(qtde).setScale(2, BigDecimal.ROUND_HALF_DOWN));
					
					BigDecimal diferenca = new BigDecimal(100.0);
					diferenca = diferenca.setScale(2, BigDecimal.ROUND_HALF_DOWN);
					diferenca = diferenca.subtract(valorTodosMeses);
					
					System.out.println("=");
					System.out.println("=");
					System.out.println("==== Mes = " + valorMes.doubleValue());
					System.out.println("==== Total = " + valorTodosMeses.doubleValue());
					System.out.println("==== Diff = " + diferenca.doubleValue());
					System.out.println("==== TOTAL 1 = " + (valorMes.doubleValue() + diferenca.doubleValue()));
					System.out.println("==== TOTAL 2 = " + (valorTodosMeses.doubleValue() + diferenca.doubleValue()));
					
					int aux = 1;
					for(HashMap<PrjEtapaProjeto, PrjCronogramaFisico> hm : hmCronogramaFisicoList) {
						for(PrjEtapaProjeto e : hm.keySet()) {
							if(e.equals(etapa)) {
								PrjCronogramaFisico c = hm.get(e);
								if(c.getFlag().equals("PRJ")) {
									if(aux != qtde) {
										c.setValorPrevisto(valorMes.doubleValue());
									} else {
										BigDecimal temp = new BigDecimal(valorMes.doubleValue()); 
										temp = temp.setScale(2, BigDecimal.ROUND_HALF_DOWN);
										temp = temp.add(diferenca);
										
										c.setValorPrevisto(temp.doubleValue());
									}
									aux++;
								}
							}
						}
					}
				}
			}
		}
		
		return hmCronogramaFisicoList;
	}
	
	public HashMap<PrjEtapaProjeto, Double> getHmTotais() {
		HashMap<PrjEtapaProjeto, Double> hmTotais = new HashMap<PrjEtapaProjeto, Double>();
		
		for(HashMap<PrjEtapaProjeto, PrjCronogramaFisico> hm : this.getHmCronogramaFisicoList()) {
			for(PrjEtapaProjeto e : hm.keySet()) {
				PrjCronogramaFisico c = hm.get(e);
				if(! c.getFlag().equals("X")) {
					Double d = hmTotais.get(e);
					if(d == null) d = 0.0;
					
					BigDecimal b = new BigDecimal(d.doubleValue());
					b = b.add(new BigDecimal(c.getValorPrevisto() == null ? 0.0 : c.getValorPrevisto().doubleValue()));
					b = b.setScale(2, BigDecimal.ROUND_HALF_DOWN);
					
					hmTotais.put(e, b.doubleValue());
				}
			}
		}
		
		return hmTotais;
	}

	@Begin(join=true, flushMode=FlushModeType.MANUAL)
	public String lancar() throws Exception {
		prjEtapaProjeto = null;
		return "cad-etapasprevistas-edit";
	}
	
	@End
	public String cancel() throws Exception {
		return "cad-etapasprevistas-find";
	}
	
	public String save() throws Exception {
		HashMap<PrjEtapaProjeto, Double> hmTotais = this.getHmTotais();
		for(PrjEtapaProjeto e : hmTotais.keySet()) {
			Double d = hmTotais.get(e);
			if(d == null || d != 100.0) {
				
				int i=1;
				for(PrjEtapaProjeto et : cicloProjeto.getPrjCicloProjeto().getEtapaList()) {
					if(et.equals(e)) {
						break;
					}
					i++;
				}
				
				facesMessages.add(FacesMessage.SEVERITY_ERROR, "A soma dos percentuais é diferente de 100 na etapa: " + i);
				return "";
			}
		}
		
		for(HashMap<PrjEtapaProjeto, PrjCronogramaFisico> hm : this.getHmCronogramaFisicoList()) {
			for(PrjEtapaProjeto e : hm.keySet()) {
				PrjCronogramaFisico c = hm.get(e);
				if(! c.getFlag().equals("X")) {
					if(c.getId() == null) {
						facade.insert(c);
					} else {
						facade.update(c);
					}
				}
			}
		}
		
		facesMessages.add(FacesMessage.SEVERITY_INFO, "Dados alterados com sucesso");
		Conversation.instance().end();
		return cancel();
	}
	
	@Destroy @Remove
	public void destroy() { }

	public PrjEtapaProjeto getPrjEtapaProjetoSelected() {
		return prjEtapaProjeto;
	}

	public void selectEtapa(ActionEvent evt) {
		Integer id = Integer.parseInt(Utilits.findParamByName(evt.getComponent(), "p_id_etapa").toString());
		
		for(PrjEtapaProjeto etapa : cicloProjeto.getPrjCicloProjeto().getEtapaList()) {
			if(etapa.getId().equals(id)) {
				prjEtapaProjeto = etapa;
			}
		}
	}
}
