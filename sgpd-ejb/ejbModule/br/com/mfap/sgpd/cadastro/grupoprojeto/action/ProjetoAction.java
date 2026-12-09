package br.com.mfap.sgpd.cadastro.grupoprojeto.action;

import java.util.List;

import javax.ejb.Local;

import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;
import br.com.mfap.sgpd.template.GenericAction;

@Local
public interface ProjetoAction extends GenericAction{
	public List<PrjProjeto> getAllPrjProjeto();
	public void setAllPrjProjeto(List<PrjProjeto> allPrjProjeto);
	public List<PrjProjeto> getAllPrjProjetoFromGroup();
	public void setAllPrjProjetoFromGroup(List<PrjProjeto> allPrjProjetoFromGroup);
}
