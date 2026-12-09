package br.com.mfap.sgpd.acompanhamento.memorias.action;

import java.util.HashMap;
import java.util.List;

import javax.ejb.Local;

import br.com.mfap.sgpd.cadastro.ciclo.memoria.model.CategoriaMemoria;
import br.com.mfap.sgpd.cadastro.ciclo.memoria.model.TipoMemoria;
import br.com.mfap.sgpd.template.GenericAction;

@Local
public interface ProjetoMemoriaAction extends GenericAction{
	List<TipoMemoria> getAllTipoMemoria();
	List<CategoriaMemoria> getCategoriaMemoria();
}
