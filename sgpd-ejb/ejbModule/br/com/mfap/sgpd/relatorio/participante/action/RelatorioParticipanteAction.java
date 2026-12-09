package br.com.mfap.sgpd.relatorio.participante.action;


import java.io.IOException;
import java.util.Date;
import java.util.List;
import javax.ejb.Local;

import br.com.mfap.sgpd.prj.pessoa.model.PrjPessoa;
import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;
import br.com.mfap.sgpd.cadastro.grupoprojeto.model.Projeto;
import br.com.mfap.sgpd.prj.entidade.model.PrjEntidade;
//import br.com.mfap.sgpd.acompanhamento.Mes;

@Local
public interface RelatorioParticipanteAction {

	List<Projeto> getGrupoList();
	Projeto getGrupoSelected();
	void setGrupoSelected(Projeto grupoSelected);
	
	List<PrjProjeto> getProjetoList();	
	PrjProjeto getProjetoSelected();
	void setProjetoSelected(PrjProjeto projetoSelected);
	
	List<PrjEntidade> getEntidadeList();
	PrjEntidade getEntidadeSelected();
	void setEntidadeSelected(PrjEntidade entidadeSelected);
	
	List<PrjPessoa> getParticipanteList();
	PrjPessoa getParticipanteSelected();
	void setParticipanteSelected(PrjPessoa participanteSelected);
	
	Date getDataInicial();
	void setDataInicial(Date dataInicialSelected);
	
	String getHorasMensaisMax();
	void setHorasMensaisMax(String horasMensaisMax);

	Date getDataFinal();
	void setDataFinal(Date dataFinalSelected);
	
	public void AbrirRelatorioGeral() throws IOException;
	public void AbrirRelatorioMensal() throws IOException;
	public void AbrirRelatorioAnual() throws IOException;
	public void AbrirRelatorioCiclo() throws IOException;	
	
	void destroy();	
}
