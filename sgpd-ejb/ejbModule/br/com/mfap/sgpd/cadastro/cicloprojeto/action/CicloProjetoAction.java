package br.com.mfap.sgpd.cadastro.cicloprojeto.action;

import java.util.List;

import javax.ejb.Local;

import br.com.mfap.sgpd.cadastro.centrocusto.model.CentroCusto;
import br.com.mfap.sgpd.cadastro.ciclo.model.Ciclo;
import br.com.mfap.sgpd.cadastro.ordem.model.Ordem;
import br.com.mfap.sgpd.template.GenericAction;

@Local
public interface CicloProjetoAction extends GenericAction{
	public List<Ciclo> getListCiclos();
	public void setListCiclos(List<Ciclo> listCiclos);
	
	List<Ordem> getOdiList();
	List<Ordem> getOdsList();
	List<CentroCusto> getCciList();
	List<CentroCusto> getCcdList();
}
