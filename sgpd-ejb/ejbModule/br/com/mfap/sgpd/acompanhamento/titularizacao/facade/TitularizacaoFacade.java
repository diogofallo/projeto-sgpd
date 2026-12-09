package br.com.mfap.sgpd.acompanhamento.titularizacao.facade;

import java.util.List;

import javax.ejb.Local;

import br.com.mfap.sgpd.acompanhamento.titularizacao.model.PrjTituloCapacitacao;
import br.com.mfap.sgpd.acompanhamento.titularizacao.model.Titularizacao;
import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjCicloProjeto;
import br.com.mfap.sgpd.prj.entidade.model.PrjEntidade;
import br.com.mfap.sgpd.prj.pessoa.model.PrjPessoa;
import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;
import br.com.mfap.sgpd.template.GenericFacade;

@Local
public interface TitularizacaoFacade extends GenericFacade<Titularizacao> {
	
	List<Titularizacao> findByCiclo(PrjCicloProjeto prjCicloProjeto);
	
	List<PrjTituloCapacitacao> findAllTitulo();
	List<PrjPessoa> findAllParticipante(PrjProjeto projeto);
	List<PrjEntidade> findAllEntidade();
}
