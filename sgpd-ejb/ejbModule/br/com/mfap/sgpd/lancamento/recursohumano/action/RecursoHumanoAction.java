package br.com.mfap.sgpd.lancamento.recursohumano.action;

import java.util.HashMap;
import java.util.List;

import javax.ejb.Local;

import br.com.mfap.sgpd.cadastro.cicloprojeto.model.CicloProjeto;
import br.com.mfap.sgpd.cadastro.classecontabil.model.ClasseContabil;
import br.com.mfap.sgpd.lancamento.recursohumano.model.DistribuicaoRecursoHumano;
import br.com.mfap.sgpd.prj.entidade.model.PrjProjetoEntidade;
import br.com.mfap.sgpd.prj.participante.model.PrjProjetoParticipante;

@Local
public interface RecursoHumanoAction {
	PrjProjetoParticipante getSelected();
	void setSelected(PrjProjetoParticipante selected);
	
	boolean isEditable();
	
	CicloProjeto getCicloProjeto();
	void setCicloProjeto(CicloProjeto cicloProjeto);
	
	void factory();
	void select();
	String view();
	String edit();
	void destroy();
	
	void reset();
	
	Double getTotalParticipantes();
	double getTotalSelectedByCiclo();
	
	List<CicloProjeto> getCicloProjetoList();
	HashMap<Byte, String> getHmLabelMes();
	
	List<ClasseContabil> getClasseContabilList();
	
	List<DistribuicaoRecursoHumano> getDistribuicaoList();
	double getTotalDistribuido();
	List<HashMap<PrjProjetoEntidade, Double>> getHmValorDistribuidoMesList();
	HashMap<Integer, Double> getHmTotalMes();
	
	String save() throws Exception;
	String cancel() throws Exception;
}
