package br.com.mfap.sgpd.prj.core.ativo.facade;

import java.util.List;

import javax.ejb.Local;

import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;
import br.com.mfap.sgpd.template.GenericFacade;

@Local
public interface PrjProjetoAtivoFacade extends GenericFacade<PrjProjeto> {
	List<PrjProjeto> findProjeto(String nome, String titulo);
	List<PrjProjeto> findByNome(String nome);
}
