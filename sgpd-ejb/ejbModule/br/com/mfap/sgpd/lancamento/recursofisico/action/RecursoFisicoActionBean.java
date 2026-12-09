package br.com.mfap.sgpd.lancamento.recursofisico.action;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;
import java.util.List;

import javax.ejb.EJB;
import javax.ejb.Remove;
import javax.ejb.Stateful;
import javax.faces.application.FacesMessage;
import javax.faces.model.SelectItem;
import javax.persistence.EntityManager;

import org.jboss.seam.Component;
import org.jboss.seam.ScopeType;
import org.jboss.seam.annotations.Begin;
import org.jboss.seam.annotations.Destroy;
import org.jboss.seam.annotations.End;
import org.jboss.seam.annotations.Factory;
import org.jboss.seam.annotations.FlushModeType;
import org.jboss.seam.annotations.In;
import org.jboss.seam.annotations.Name;
import org.jboss.seam.annotations.Out;
import org.jboss.seam.annotations.Scope;
import org.jboss.seam.annotations.datamodel.DataModel;
import org.jboss.seam.annotations.datamodel.DataModelSelection;
import org.jboss.seam.core.FacesMessages;

import sun.security.util.BigInt;

import br.com.mfap.sgpd.cadastro.cicloprojeto.model.CicloProjeto;

import br.com.mfap.sgpd.cadastro.classecontabil.facade.ClasseContabilFacade;
import br.com.mfap.sgpd.cadastro.centrocusto.facade.CentroCustoFacade;

import br.com.mfap.sgpd.cadastro.classecontabil.model.ClasseContabil;
import br.com.mfap.sgpd.cadastro.ordem.model.Ordem;
import br.com.mfap.sgpd.lancamento.recursofisico.facade.DistribuicaoRecursoFisicoCusteadoraFacade;
import br.com.mfap.sgpd.lancamento.recursofisico.facade.DistribuicaoRecursoFisicoFacade;
import br.com.mfap.sgpd.lancamento.recursofisico.facade.RecursoFisicoFacade;
import br.com.mfap.sgpd.lancamento.recursofisico.model.DistribuicaoRecursoFisico;
import br.com.mfap.sgpd.lancamento.recursofisico.model.DistribuicaoRecursoFisicoCusteadora;
import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjCicloProjeto;
import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjCronogramaFisico;
import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjEtapaProjeto;
import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjValorRubricaCicloEntidade;
import br.com.mfap.sgpd.prj.desembolso.model.PrjProjetoDesembolsoRecurso;
import br.com.mfap.sgpd.prj.entidade.model.PrjEntidade;
import br.com.mfap.sgpd.prj.entidade.model.PrjProjetoEntidade;
import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;
import br.com.mfap.sgpd.prj.recurso.model.PrjProjetoRecurso;
import br.com.mfap.sgpd.prj.rubricaaneel.model.PrjRubricaMenor;
import br.com.mfap.sgpd.cadastro.centrocusto.model.TipoCentroCusto;

@Stateful @Name("recursoFisico") @Scope(ScopeType.CONVERSATION)
public class RecursoFisicoActionBean implements RecursoFisicoAction {
	@EJB
	private DistribuicaoRecursoFisicoFacade facade;

	@EJB
	private RecursoFisicoFacade recursoFisicoFacade;
	
	@EJB
	private ClasseContabilFacade classeContabilFacade;

	@EJB
	private CentroCustoFacade centroCustoFacade;
	
	@EJB
	private DistribuicaoRecursoFisicoCusteadoraFacade custeadoraFacade;
	
	@In
	private FacesMessages facesMessages;
	
	@In(required=false, scope=ScopeType.SESSION, value="prj.ativo")
	private PrjProjeto projeto;
	
	@DataModel("recursoFisicoResultList")
	private List<PrjProjetoRecurso> resultList;
	
	@Out(required=false, scope=ScopeType.CONVERSATION, value="recursoFisicoSelected") @DataModelSelection("recursoFisicoResultList")
	private PrjProjetoRecurso selected;
	
	private boolean editable;
	
	private CicloProjeto cicloProjeto;
	private HashMap<Byte, String> hmLabelMes;
	private HashMap<String, List<SelectItem>> hmCCRubrica;
	
	private HashMap<PrjProjetoEntidade, Double> hmValorEntidade;
	private List<HashMap<PrjProjetoEntidade, Double>> hmValorEntidadeMesList;
	
	private List<DistribuicaoRecursoFisicoCusteadora> custeadoraList;
	private HashMap<CicloProjeto, List<DistribuicaoRecursoFisico>> hmDistribuicaoList;
	
	public boolean isEditable() { return editable; }
	
	public CicloProjeto getCicloProjeto() { return cicloProjeto; }
	public void setCicloProjeto(CicloProjeto cicloProjeto) {
		if(this.cicloProjeto == null || (! this.cicloProjeto.equals(cicloProjeto)))
			this.reset();
		
		this.cicloProjeto = cicloProjeto;
	}
	
	@Begin(join=true, flushMode=FlushModeType.MANUAL)
	@Factory("recursoFisicoResultList")
	public void factory() {
		resultList = projeto.getProjetoRecursoList();
		
		if(projeto.getCicloList() != null && projeto.getCicloList().size() > 0) {
			if(projeto.getCicloList().get(0).getCicloProjeto() != null) {
				this.setCicloProjeto(projeto.getCicloList().get(0).getCicloProjeto());
			}
		}
		
		this.reset();
		hmDistribuicaoList = null;
	}

	public void select() { 
		this.reset();
		hmDistribuicaoList = null;
	}
	
	public String view() {
		String ret = this.edit();
		editable = false;
		
		return ret;
	}
	
	public String edit() {
		editable = true;
		boolean allCiclos = true;
		
		for(PrjCicloProjeto c : projeto.getCicloList()) {
			if(c.getCicloProjeto() == null) {
				allCiclos = false;
				break;
			}
		}
		
		if(! allCiclos) {
			facesMessages.addFromResourceBundle(FacesMessage.SEVERITY_ERROR, "cicloprojeto.no_defined");
			return "";
		} else {
			List<DistribuicaoRecursoFisico> l = null;
			try {
				l = facade.findDistribuicaoByRecurso(selected);
			} catch (Exception e) {
				e.printStackTrace();
			}
			
			if(l != null && l.size() > 0) {
				hmDistribuicaoList = new HashMap<CicloProjeto, List<DistribuicaoRecursoFisico>>();
				for(DistribuicaoRecursoFisico d : l) {
					hmDistribuicaoList.put(d.getCicloProjeto().getCicloProjeto(), new ArrayList<DistribuicaoRecursoFisico>());
				}
				
				for(CicloProjeto c : hmDistribuicaoList.keySet()) {
					List<DistribuicaoRecursoFisico> listAdd = new ArrayList<DistribuicaoRecursoFisico>();
					for(DistribuicaoRecursoFisico d : l) {
						if(d.getCicloProjeto().equals(c.getPrjCicloProjeto())) {
							listAdd.add(d);
						}
					}
					
					if(listAdd.size() > 0) {
						hmDistribuicaoList.put(c, listAdd);
					}
				}
			}
			
			return "cad-recursosfisicos-edit";
		}
	}
	
	@Destroy @Remove
	public void destroy() { }
	
	public void reset() {
		hmValorEntidade = null;
		hmValorEntidadeMesList = null;
		hmLabelMes = null;
		custeadoraList = null;
	}
	
	// Metodos para os calculos
	
	public List<DistribuicaoRecursoFisicoCusteadora> getCusteadoraList() {
		if(custeadoraList == null) {
			custeadoraList = new ArrayList<DistribuicaoRecursoFisicoCusteadora>();
			
			for(PrjProjetoEntidade e : projeto.getProjetoEntidadeList()) {
				DistribuicaoRecursoFisicoCusteadora dist = custeadoraFacade.findDistribuicao(selected, e, cicloProjeto.getPrjCicloProjeto());
				if(dist == null) {
					dist = new DistribuicaoRecursoFisicoCusteadora();
					dist.setProjetoRecurso(selected);
					dist.setProjetoEntidade(e);
					dist.setPrjCicloProjeto(cicloProjeto.getPrjCicloProjeto());
					dist.setValor(this.getHmValorEntidade().get(e));
					dist.setBCusteadora(dist.getValor() != null && dist.getValor() > 0.0);
				}
				custeadoraList.add(dist);
			}
		}
		
		for(DistribuicaoRecursoFisicoCusteadora dist : custeadoraList) {
			if(! dist.isBCusteadora()) {
				dist.setValor(null);
			}
		}
		
		return custeadoraList;
	}
	
	public double getTotalRecursos() {
		double d = 0;
		
		for(PrjProjetoRecurso r : resultList) {
			d += r.getCustoTotal();
		}
		
		return d;
	}
	
	public double getTotalSelectedByCiclo() {
		double total = 0;
		
		List<DistribuicaoRecursoFisicoCusteadora> l = this.getCusteadoraList();
		for(DistribuicaoRecursoFisicoCusteadora dist : l) {
			total += dist.getValor() == null ? 0.0 : dist.getValor();
		}
		
		return total;
	}
	
	private double getTotalSelectedByCiclo(CicloProjeto ciclo) {
		// buscando quantidade de meses em todos os ciclos
		double qtdeTodosCiclos = 0.0;
		for(PrjProjetoDesembolsoRecurso d : selected.getDesembolsoRecursoList()) {
			qtdeTodosCiclos += d.getQuantidade();
		}
		
		// buscando quantidade de meses do ciclo selecionado
		double total = 0;
		double qtdeCiclo = 0;
		for(PrjEtapaProjeto e : ciclo.getPrjCicloProjeto().getEtapaList()) {
			for(PrjCronogramaFisico cf : e.getCronogramaFisicoList()) {
				for(PrjProjetoDesembolsoRecurso d : cf.getDesembolsoRecursoList()) {
					if(d.getRecurso().equals(selected)) {
						qtdeCiclo += d.getQuantidade();
					}
				}
			}
			
			total = selected.getCustoTotal() / qtdeTodosCiclos * qtdeCiclo;
		}
		
		return total;
	}

	public List<CicloProjeto> getCicloProjetoList() {
		List<CicloProjeto> l = new ArrayList<CicloProjeto>();
		for(PrjCicloProjeto c : projeto.getCicloList()) {
			l.add(c.getCicloProjeto());
		}
		
		return l;
	}
	
	public HashMap<PrjProjetoEntidade, Double> getHmValorEntidade() {
		if(hmValorEntidade == null) {
			double totalRubrica = 0;
			
			// buscando totais que as entidades tem na rubrica 
			hmValorEntidade = new HashMap<PrjProjetoEntidade, Double>();
			for(PrjValorRubricaCicloEntidade vlr : cicloProjeto.getPrjCicloProjeto().getValorRubricaCicloEntidadeList()) {
				if(selected.getRubricaMenor().getRubricaAneel().equals(vlr.getRubricaAneel())) {
					Double d = hmValorEntidade.get(vlr.getProjetoEntidade());
					if(d == null) 
						d = 0.0;
					
					totalRubrica += vlr.getTotal();
					d += vlr.getTotal();
					hmValorEntidade.put(vlr.getProjetoEntidade(), d);
				}
			}
			
			// calculando percentual do produto selecionado dentro do total
			for(PrjProjetoEntidade e : hmValorEntidade.keySet()) {
				double perc = hmValorEntidade.get(e) * 100 / totalRubrica;
				hmValorEntidade.put(e, this.getTotalSelectedByCiclo(cicloProjeto) * perc / 100);
			}
		}
		
		return hmValorEntidade;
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

	public List<HashMap<PrjProjetoEntidade, Double>> getHmValorEntidadeMesList() {
		//if(hmValorEntidadeMesList == null) {
			hmValorEntidadeMesList = new ArrayList<HashMap<PrjProjetoEntidade, Double>>();
			
			double total = 0;
			// Buscando a quantidade nos meses
			HashMap<Integer,Double> hm = new HashMap<Integer, Double>();
			for(int i=1; i<=12; i++) {
				for(PrjProjetoDesembolsoRecurso d : selected.getDesembolsoRecursoList()) {
					if(d.getCronogramaFisico().getMes().equals(i)) {
						if(d.getCronogramaFisico().getEtapa().getCiclo().getCicloProjeto().equals(cicloProjeto)) {
							if (hm.get(i) != null)
								hm.put(i, hm.get(i) + d.getQuantidade());
							else
								hm.put(i, d.getQuantidade());
							total += d.getQuantidade();
						}
					}
				}
			}
			
			if(custeadoraList == null)
				this.getCusteadoraList();
			
			for(int i=1; i<=12; i++) {
				Double qtde = hm.get(i);
				
				HashMap<PrjProjetoEntidade, Double> hmAdd = new HashMap<PrjProjetoEntidade, Double>();
				for(DistribuicaoRecursoFisicoCusteadora d : custeadoraList) {
					if(qtde == null) {
						hmAdd.put(d.getProjetoEntidade(), 0.0);
					} else {
						Double valor = d.getValor() == null ? 0.0 : d.getValor();
						hmAdd.put(d.getProjetoEntidade(), valor / total * qtde);
					}
				}
				
				hmValorEntidadeMesList.add(hmAdd);
			}
		//}
		
		return hmValorEntidadeMesList;
	}
	
	// Distribuição

	public List<TipoCentroCusto> getTipoCentroCustoList() {
		return centroCustoFacade.findAllTipo();
	}
	
	public HashMap<String, List<SelectItem>> getClasseContabilAplicacaoList() {
		if(hmCCRubrica == null) {
			hmCCRubrica = new HashMap<String, List<SelectItem>>();
			List<ClasseContabil> l = classeContabilFacade.findByRubricaAndDescricao(null, selected.getRubricaMenor());
			List<SelectItem> lProprio = new ArrayList<SelectItem>();
			List<SelectItem> lTerceiro = new ArrayList<SelectItem>();			
			for(ClasseContabil cc : l) {
				if (cc.getAplicacao().getId()==1) 
					lProprio.add(new SelectItem(cc, cc.getNumero()));
				else
				lTerceiro.add(new SelectItem(cc, cc.getNumero()));
			}
			hmCCRubrica.put("S", lProprio);
			hmCCRubrica.put("N", lTerceiro);		
		}
		return hmCCRubrica;
		//return classeContabilFacade.findByRubricaAndDescricao(null, selected.getRubricaMenor());
	}

	public List<ClasseContabil> getClasseContabilList() {
		return classeContabilFacade.findByRubricaAndDescricao(null, selected.getRubricaMenor());
	}
	public List<ClasseContabil> getTipoRecursoFisicoList() {
		return null;
	}
	
	public List<DistribuicaoRecursoFisico> getDistribuicaoList() {
		if(hmDistribuicaoList == null) {
			hmDistribuicaoList = new HashMap<CicloProjeto, List<DistribuicaoRecursoFisico>>();
		}
		
		List<DistribuicaoRecursoFisico> distribuicaoList = hmDistribuicaoList.get(cicloProjeto);
		if(distribuicaoList == null) {
			distribuicaoList = new ArrayList<DistribuicaoRecursoFisico>();
			hmDistribuicaoList.put(cicloProjeto, distribuicaoList);
		}
		
		for(PrjProjetoEntidade e : projeto.getProjetoEntidadeList()) {
			DistribuicaoRecursoFisico drf = new DistribuicaoRecursoFisico();
			drf.setProjetoEntidade(e);
			drf.setRecurso(selected);
			drf.setCicloProjeto(cicloProjeto.getPrjCicloProjeto());
			drf.setBAdquirinte(false);
			
			if(! distribuicaoList.contains(drf))
				distribuicaoList.add(drf);
		}
		
		for(DistribuicaoRecursoFisico drf : distribuicaoList) {
			if(! drf.isBAdquirinte()) {
				drf.setValor(null);
				drf.setClasseContabil(null);
			} else {
				if(drf.getValor() == null) {
					drf.setValor(0.0);
				}
			}
		}
		
		return distribuicaoList;
	}
	
	public double getTotalDistribuido() {
		return this.getTotalDistribuidoByCiclo(cicloProjeto);
	}
	
	private double getTotalDistribuidoByCiclo(CicloProjeto ciclo) {
		double d = 0.0;
		
		List<DistribuicaoRecursoFisico> distribuicaoList = hmDistribuicaoList.get(ciclo);
		if(distribuicaoList != null) {
			for(DistribuicaoRecursoFisico drf : distribuicaoList) {
				if(drf.isBAdquirinte() && drf.getCicloProjeto().equals(ciclo.getPrjCicloProjeto())) {
					d += (drf.getValor() == null ? 0.0 : drf.getValor());
				}
			}
		}
		
		return d;
	}
	
	private double getTotalProponente() {
		for(DistribuicaoRecursoFisicoCusteadora dist : custeadoraList) {
			if(dist.getProjetoEntidade().getBProponente()) {
				return dist.getValor() == null ? 0.0 : dist.getValor();
			}
		}
		
		return 0.0;
	}
	
	public List<HashMap<PrjProjetoEntidade, Double>> getHmValorDistribuidoMesList() {
		List<HashMap<PrjProjetoEntidade, Double>> l = new ArrayList<HashMap<PrjProjetoEntidade,Double>>();
			
		double total = 0;
		// Buscando a quantidade nos meses
		HashMap<Integer,Double> hm = new HashMap<Integer, Double>();
		for(int i=1; i<=12; i++) {
			for(PrjProjetoDesembolsoRecurso d : selected.getDesembolsoRecursoList()) {
				if(d.getCronogramaFisico().getMes().equals(i)) {
					if(d.getCronogramaFisico().getEtapa().getCiclo().getCicloProjeto().equals(cicloProjeto)) {
						hm.put(i, d.getQuantidade());
						total += d.getQuantidade();
					}
				}
			}
		}
			
			
		for(int i=1; i<=12; i++) {
			Double qtde = hm.get(i);
			
			HashMap<PrjProjetoEntidade, Double> hmAdd = new HashMap<PrjProjetoEntidade, Double>();
			List<DistribuicaoRecursoFisico> distribuicaoList = this.getDistribuicaoList();
			
			for(DistribuicaoRecursoFisico d : distribuicaoList) {
				if(qtde == null) {
					hmAdd.put(d.getProjetoEntidade(), 0.0);
				} else {
					Double valor = d.getValor() == null ? 0.0 : d.getValor();
					hmAdd.put(d.getProjetoEntidade(), valor / total * qtde);
				}
			}
			
			l.add(hmAdd);
		}
		
		return l;
	}
	
	public HashMap<Integer, Double> getHmTotalMesCusteadora() {
		HashMap<Integer, Double> hmTotal = new HashMap<Integer, Double>();
		List<HashMap<PrjProjetoEntidade, Double>> l = getHmValorEntidadeMesList();
		
		int i=0;
		for(HashMap<PrjProjetoEntidade, Double> hm : l) {
			double d = 0;
			for(PrjProjetoEntidade e : hm.keySet()) {
				d += hm.get(e) == null ? 0.0 : hm.get(e);
			}
			
			hmTotal.put(i, d);
			i++;
		}
		
		return hmTotal;
	}
	
	public HashMap<Integer, Double> getHmTotalMesAdquirinte() {
		HashMap<Integer, Double> hmTotal = new HashMap<Integer, Double>();
		List<HashMap<PrjProjetoEntidade, Double>> l = getHmValorDistribuidoMesList();
		
		int i=0;
		for(HashMap<PrjProjetoEntidade, Double> hm : l) {
			double d = 0;
			for(PrjProjetoEntidade e : hm.keySet()) {
				d += hm.get(e) == null ? 0.0 : hm.get(e);
			}
			
			hmTotal.put(i, d);
			i++;
		}
		
		return hmTotal;
	}
	
	// Save e Cancel
	public String save() throws Exception {
		//for(CicloProjeto c : hmDistribuicaoList.keySet()) {
			double totalCusteadora = 0;
			for(DistribuicaoRecursoFisicoCusteadora dist : custeadoraList) {
				totalCusteadora += dist.getValor() == null ? 0.0 : dist.getValor();
			}
			totalCusteadora = new BigDecimal(totalCusteadora).setScale(2, BigDecimal.ROUND_HALF_DOWN).doubleValue();
			double totalRecurso = new BigDecimal(this.getTotalSelectedByCiclo(cicloProjeto)).setScale(2, BigDecimal.ROUND_HALF_DOWN).doubleValue();
			if(totalCusteadora != totalRecurso) {
				facesMessages.add(FacesMessage.SEVERITY_ERROR, "Os valores das custeadoras estão distribuidos de forma incorreta no ciclo: " + cicloProjeto.getCiclo().getSigla());
				facesMessages.add(FacesMessage.SEVERITY_ERROR, "Custo total do recurso: " + DecimalFormat.getCurrencyInstance().format(totalRecurso));
				facesMessages.add(FacesMessage.SEVERITY_ERROR, "Valor distribuido: " + DecimalFormat.getCurrencyInstance().format(totalCusteadora));
				//cicloProjeto = c;
				return "";
			}
			
			//double tSelected = this.getTotalSelectedByCiclo(c);
			double tSelected = this.getTotalProponente();
			tSelected = new BigDecimal(tSelected).setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue();
			
			double tDistribuido = this.getTotalDistribuidoByCiclo(cicloProjeto); 
			tDistribuido = new BigDecimal(tDistribuido).setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue();
			
			if(tDistribuido != tSelected) {
				facesMessages.add(FacesMessage.SEVERITY_ERROR, "Os valores estão distribuidos de forma incorreta no ciclo: " + cicloProjeto.getCiclo().getSigla());
				facesMessages.add(FacesMessage.SEVERITY_ERROR, "Valor da proponente: " + DecimalFormat.getCurrencyInstance().format(tSelected));
				facesMessages.add(FacesMessage.SEVERITY_ERROR, "Valor distribuido: " + DecimalFormat.getCurrencyInstance().format(tDistribuido));
				//cicloProjeto = c;
				return "";
			}
			
			List<DistribuicaoRecursoFisico> l = hmDistribuicaoList.get(cicloProjeto);
			for(DistribuicaoRecursoFisico d : l) {
				if(d.isBAdquirinte()) {
					if(d.getValor() == null || d.getValor() <= 0) {
						facesMessages.add(FacesMessage.SEVERITY_ERROR, "A entidade " + d.getProjetoEntidade().getEntidade().getSigla() + " é adiquirinte e não possui valor distribuido");
						return "";
					}
					
					if(d.getClasseContabil() == null) {
						facesMessages.add(FacesMessage.SEVERITY_ERROR, "Não foi definido a classe contabil para o lançamento da entidade " + d.getProjetoEntidade().getEntidade().getSigla());
						return "";
					}
				} else {
					d.setValor(null);
					d.setClasseContabil(null);
				}
			}
		//}
			
		if (selected == null) {
			facesMessages.add(FacesMessage.SEVERITY_ERROR, "Nenhum recurso foi selecionado");
			return("");
		}
		if (selected.getTipoCentroCusto() == null) {
			facesMessages.add(FacesMessage.SEVERITY_ERROR, "Nenhum tipo de custo foi selecionado");
			return("");
		}
		
		List<DistribuicaoRecursoFisico> ld = hmDistribuicaoList.get(cicloProjeto);
		for(DistribuicaoRecursoFisico d : ld) {
			if(d.getId() == null) {
				facade.insert(d);
			} else {
				facade.update(d);
			}
		}
		
		for(DistribuicaoRecursoFisicoCusteadora dist : custeadoraList) {
			if(dist.getId() == null) {
				custeadoraFacade.insert(dist);
			} else {
				custeadoraFacade.update(dist);
			}
		}
		
		recursoFisicoFacade.update(selected);
		
		facesMessages.addFromResourceBundle("default.edit.message.saved");
		
		//Conversation.instance().end();
		//return cancel();
		
		((EntityManager) Component.getInstance("em")).flush();		
		return "";
	}
	
	@End
	public String cancel() throws Exception {
		selected = null;
		((EntityManager) Component.getInstance("em")).flush();
		return "cad-recursosfisicos-find";
	}
}
