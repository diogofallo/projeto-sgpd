package br.com.mfap.sgpd.prj.core.upload.facade;

import java.util.List;

import javax.ejb.Local;

import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;

@Local
public interface PrjFacade {
	void process(String nome, byte[] data) throws Exception;
	List<PrjProjeto> findByNome(String nome);	
}
