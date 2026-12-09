package br.com.mfap.sgpd.acompanhamento.memorias.facade;

import java.util.List;

import javax.ejb.Local;

import br.com.mfap.sgpd.acompanhamento.memorias.model.ProjetoMemoria;
import br.com.mfap.sgpd.cadastro.centrocusto.model.CentroCusto;
import br.com.mfap.sgpd.cadastro.ciclo.memoria.model.CategoriaMemoria;
import br.com.mfap.sgpd.cadastro.ciclo.memoria.model.TipoMemoria;
import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;
import br.com.mfap.sgpd.template.GenericFacade;

@Local
public interface ProjetoMemoriaFacade  extends GenericFacade<ProjetoMemoria>{

	List<ProjetoMemoria> findByProjetoTituloTipoCategoria(PrjProjeto prjProjeto, String titulo, TipoMemoria tipoMemoria, CategoriaMemoria categotiaMemoria );
	List<TipoMemoria> getAllTipoMemoria();
	List<CategoriaMemoria> getCategoriaMemoria(TipoMemoria tipoMemoria);
}
