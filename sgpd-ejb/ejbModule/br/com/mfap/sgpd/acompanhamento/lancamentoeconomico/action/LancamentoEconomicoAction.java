package br.com.mfap.sgpd.acompanhamento.lancamentoeconomico.action;

import java.util.List;
import java.util.Map;

import javax.ejb.Local;
import javax.faces.model.SelectItem;

import br.com.mfap.sgpd.acompanhamento.Mes;
import br.com.mfap.sgpd.acompanhamento.lancamentoeconomico.model.LancamentoRecursoFisico;
import br.com.mfap.sgpd.acompanhamento.lancamentoeconomico.model.LancamentoRecursoHumano;
import br.com.mfap.sgpd.cadastro.cicloprojeto.model.CicloProjeto;
import br.com.mfap.sgpd.cadastro.classecontabil.model.ClasseContabil;

@Local
public interface LancamentoEconomicoAction {
	List<CicloProjeto> getCicloProjetoList();
	
	CicloProjeto getCicloProjeto();
	void setCicloProjeto(CicloProjeto cicloProjeto);
	
	List<Mes> getMesList();
	Mes getMesSelected();
	void setMesSelected(Mes mesSelected);
	
	public boolean isExibeDiferenca();
	
	List<LancamentoRecursoHumano> getRecursoHumanoDiretoList();
	List<LancamentoRecursoHumano> getRecursoHumanoTerceiroList();
	
	List<LancamentoRecursoFisico> getRecursoFisicoDiretoList();
	List<LancamentoRecursoFisico> getRecursoFisicoTerceiroList();
	
	List<SelectItem> getOrdemList();
	List<SelectItem> getCentroCustoList();
	List<SelectItem> getRubricaMenorList();
	
	void destroy();
	
	String diferencaOk() throws Exception;
	String diferencaHumano() throws Exception;
	String diferencaFisico() throws Exception;
	String diferencaCancelar() throws Exception;
	String lancar() throws Exception;
	

	List<ClasseContabil> getClasseContabilMaoDeObraPropriaList();
	List<ClasseContabil> getClasseContabilMaoDeObraTerceiroList();
	List<ClasseContabil> getAllClasseContabil();
	
	Map getClasseContabilByRecursoProprio();	
	Map getClasseContabilByRecursoTerceiro();
	
	double getTotalHumanoProprioPrevisto();
	double getTotalHumanoProprioRealizado();
	double getTotalHumanoTerceiroPrevisto();
	double getTotalHumanoTerceiroRealizado();
	
	double getTotalFisicoProprioPrevisto();
	double getTotalFisicoProprioRealizado();
	double getTotalFisicoTerceiroPrevisto();
	double getTotalFisicoTerceiroRealizado();
	
	String cancel() throws Exception;
	String save() throws Exception;
}
