package br.com.mfap.sgpd.lancamento.entidadeprojeto.facade;

import java.util.List;

import javax.ejb.Local;

import br.com.mfap.sgpd.prj.entidade.model.PrjEntidade;
import br.com.mfap.sgpd.prj.entidade.model.PrjFuncaoEntidade;
import br.com.mfap.sgpd.prj.entidade.model.PrjProjetoEntidade;
import br.com.mfap.sgpd.prj.participante.model.PrjCategoriaParticipante;
import br.com.mfap.sgpd.prj.participante.model.PrjFuncaoParticipante;
import br.com.mfap.sgpd.prj.participante.model.PrjProjetoParticipante;
import br.com.mfap.sgpd.prj.pessoa.model.PrjPessoa;
import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;
import br.com.mfap.sgpd.template.GenericFacade;

@Local
public interface EntidadeProjetoFacade extends GenericFacade<PrjProjetoEntidade> {
	List<PrjProjetoEntidade> findProjetoEntidadeByProjetoAndFlag(PrjProjeto projeto, String flag);
	
	List<PrjEntidade> findEntidadePossibleByRazaoSocialAndCnpj(PrjProjeto projeto, String razaoSocial, String cnpj);
	
	List<PrjFuncaoEntidade> findAllFuncaoEntidade();
}
