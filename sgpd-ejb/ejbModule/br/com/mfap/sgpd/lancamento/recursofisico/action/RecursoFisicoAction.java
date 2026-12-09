package br.com.mfap.sgpd.lancamento.recursofisico.action;

import java.util.HashMap;
import java.util.List;

import javax.ejb.Local;
import javax.faces.model.SelectItem;

import br.com.mfap.sgpd.cadastro.centrocusto.model.TipoCentroCusto;
import br.com.mfap.sgpd.cadastro.cicloprojeto.model.CicloProjeto;
import br.com.mfap.sgpd.cadastro.classecontabil.model.ClasseContabil;
import br.com.mfap.sgpd.cadastro.ordem.model.Ordem;
import br.com.mfap.sgpd.lancamento.recursofisico.model.DistribuicaoRecursoFisico;
import br.com.mfap.sgpd.lancamento.recursofisico.model.DistribuicaoRecursoFisicoCusteadora;
import br.com.mfap.sgpd.prj.entidade.model.PrjProjetoEntidade;

@Local
public interface RecursoFisicoAction {
	boolean isEditable();
	
	CicloProjeto getCicloProjeto();
	void setCicloProjeto(CicloProjeto cicloProjeto);
	
	void factory();
	void select();
	String view();
	String edit();
	void destroy();
	
	void reset();
	
	double getTotalRecursos();
	double getTotalSelectedByCiclo();

	List<CicloProjeto> getCicloProjetoList();
	HashMap getHmValorEntidade();
	HashMap<Byte, String> getHmLabelMes();
	List<HashMap<PrjProjetoEntidade, Double>> getHmValorEntidadeMesList();

	List<TipoCentroCusto> getTipoCentroCustoList();
	//List<Ordem> getClasseTipoRecursoFisicoList();

	HashMap<String, List<SelectItem>> getClasseContabilAplicacaoList();
	
	List<ClasseContabil> getClasseContabilList();
	List<ClasseContabil> getTipoRecursoFisicoList();
	
	List<DistribuicaoRecursoFisico> getDistribuicaoList();
	double getTotalDistribuido();
	List<HashMap<PrjProjetoEntidade, Double>> getHmValorDistribuidoMesList();
	
	List<DistribuicaoRecursoFisicoCusteadora> getCusteadoraList();
	
	HashMap<Integer, Double> getHmTotalMesCusteadora();
	HashMap<Integer, Double> getHmTotalMesAdquirinte();
	
	String save() throws Exception;
	String cancel() throws Exception;
}
