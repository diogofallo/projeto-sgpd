package br.com.mfap.sgpd.lancamento.participanteprojeto.facade;

import java.util.List;

import javax.ejb.Local;

import br.com.mfap.sgpd.prj.entidade.model.PrjEntidade;
import br.com.mfap.sgpd.prj.participante.model.PrjCategoriaParticipante;
import br.com.mfap.sgpd.prj.participante.model.PrjFuncaoParticipante;
import br.com.mfap.sgpd.prj.participante.model.PrjProjetoParticipante;
import br.com.mfap.sgpd.prj.pessoa.model.PrjPessoa;
import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;
import br.com.mfap.sgpd.template.GenericFacade;

@Local
public interface ParticipanteProjetoFacade extends GenericFacade<PrjProjetoParticipante> {
	List<PrjProjetoParticipante> findProjetoParticipanteByProjetoAndFlag(PrjProjeto projeto, String flag);
	List<PrjProjetoParticipante> findProjetoParticipanteNotNullPessoa(PrjProjeto projeto);
	
	List<PrjPessoa> findPessoaPossible(PrjProjeto projeto, String nome, String cpf);
	List<PrjEntidade> findEntidadePossibleByPessoa(PrjPessoa pessoa, PrjProjeto ativo);
	
	List<PrjFuncaoParticipante> findAllFuncaoParticipante();
	List<PrjCategoriaParticipante> findAllCategoriaParticipante();
}
