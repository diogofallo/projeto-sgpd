package br.com.mfap.sgpd.cadastro.participante.facade;

import java.util.List;

import javax.ejb.Local;

import br.com.mfap.sgpd.cadastro.participante.model.ParticipanteSgpd;
import br.com.mfap.sgpd.prj.pessoa.model.PrjPessoa;
import br.com.mfap.sgpd.template.GenericFacade;

@Local
public interface ParticipanteFacade extends GenericFacade<ParticipanteSgpd> {
	List<PrjPessoa> findPessoaByNomeAndCpf(String nome, String cpf);
	ParticipanteSgpd findByPessoa(PrjPessoa prjPessoa);
	
}
