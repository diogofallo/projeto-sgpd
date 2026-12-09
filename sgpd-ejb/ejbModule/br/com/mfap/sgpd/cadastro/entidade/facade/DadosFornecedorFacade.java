package br.com.mfap.sgpd.cadastro.entidade.facade;

import java.util.List;

import javax.ejb.Local;

import br.com.mfap.sgpd.cadastro.entidade.model.DadosFornecedor;
import br.com.mfap.sgpd.cadastro.grupoprojeto.model.Projeto;
import br.com.mfap.sgpd.prj.entidade.model.PrjEntidade;
import br.com.mfap.sgpd.prj.entidade.model.PrjTipoEntidade;
import br.com.mfap.sgpd.template.GenericFacade;

@Local
public interface DadosFornecedorFacade extends GenericFacade<DadosFornecedor> {
	List<PrjEntidade> findEntidadeByRazaoSocial(String razaoSocial);
	List<PrjEntidade> findEntidadeByRazaoSocialAndCnpj(String razaoSocial, String cnpj); 
	DadosFornecedor findByEntidade(PrjEntidade prjEntidade);
	public Boolean TemOutro(DadosFornecedor selected);
	
	List<PrjTipoEntidade> findAllTipoEntidade();
}
