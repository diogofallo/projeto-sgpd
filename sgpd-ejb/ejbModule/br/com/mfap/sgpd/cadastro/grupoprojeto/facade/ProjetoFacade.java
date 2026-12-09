package br.com.mfap.sgpd.cadastro.grupoprojeto.facade;

import java.util.List;

import javax.ejb.Local;

import br.com.mfap.sgpd.cadastro.categorialink.model.CategoriaLink;
import br.com.mfap.sgpd.cadastro.grupoprojeto.model.Projeto;
import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;
import br.com.mfap.sgpd.template.GenericFacade;

@Local
public interface ProjetoFacade extends GenericFacade<Projeto>{
	public List<Projeto> findByTituloAndDescricao(String titulo, String descricao);
	public List<PrjProjeto> findAllPrjProjeto(Projeto p);
	public List<PrjProjeto> findAllPrjProjetoFromGroup(Projeto p);
	public Boolean TemOutro(Projeto grupo);
	public void save(Projeto projeto, List<PrjProjeto> beforePrjProjetoList, List<PrjProjeto> prjProjetoList);
}
