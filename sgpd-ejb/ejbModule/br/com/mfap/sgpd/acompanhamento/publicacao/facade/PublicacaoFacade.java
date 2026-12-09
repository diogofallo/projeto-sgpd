package br.com.mfap.sgpd.acompanhamento.publicacao.facade;

import java.util.List;

import javax.ejb.Local;

import br.com.mfap.sgpd.acompanhamento.publicacao.model.Publicacao;
import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjCicloProjeto;
import br.com.mfap.sgpd.template.GenericFacade;

@Local
public interface PublicacaoFacade extends GenericFacade<Publicacao> {
	List<Publicacao> findByCicloAndMes(PrjCicloProjeto prjCicloProjeto, Integer mes);
}
