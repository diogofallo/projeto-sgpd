package br.com.mfap.sgpd.relatorio.financeiro.action;


import java.io.IOException;
import java.util.Date;
import java.util.List;
import javax.ejb.Local;
import java.util.GregorianCalendar;
import br.com.mfap.sgpd.cadastro.cicloprojeto.model.CicloProjeto;
import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;
import br.com.mfap.sgpd.cadastro.grupoprojeto.model.Projeto;
import br.com.mfap.sgpd.prj.rubricaaneel.model.PrjRubricaMenor;
import br.com.mfap.sgpd.cadastro.classecontabil.model.ClasseContabil;
import br.com.mfap.sgpd.prj.entidade.model.PrjEntidade;
import br.com.mfap.sgpd.acompanhamento.Mes;

@Local
public interface RelatorioFinanceiroAction {

	List<Projeto> getGrupoList();
	Projeto getGrupoSelected();
	void setGrupoSelected(Projeto grupoSelected);
	
	List<PrjProjeto> getProjetoList();	
	PrjProjeto getProjetoSelected();
	void setProjetoSelected(PrjProjeto projetoSelected);
	
	List<CicloProjeto> getCicloProjetoList();
	CicloProjeto getCicloProjeto();
	void setCicloProjeto(CicloProjeto cicloprojetoSelected);
	
	List<PrjRubricaMenor> getRubricaList();
	PrjRubricaMenor getRubricaSelected();
	void setRubricaSelected(PrjRubricaMenor rubricaSelected);
	
	List<ClasseContabil> getClasseContabilList();
	ClasseContabil getClasseContabilSelected();
	void setClasseContabilSelected(ClasseContabil classecontabilSelected);
			
	Date getDataInicial();
	void setDataInicial(Date dataInicialSelected);
	
	Date getDataFinal();
	void setDataFinal(Date dataFinalSelected);
	
	
	public void AbrirRelatorioMensal() throws IOException;
	public void AbrirRelatorioAnual() throws IOException;
	public void AbrirRelatorioCiclo() throws IOException;	
	
	void destroy();	
}
