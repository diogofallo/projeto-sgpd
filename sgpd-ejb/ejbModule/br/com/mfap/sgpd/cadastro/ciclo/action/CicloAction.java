package br.com.mfap.sgpd.cadastro.ciclo.action;

import java.util.HashMap;
import java.util.List;

import javax.ejb.Local;
import javax.faces.event.ActionEvent;

import br.com.mfap.sgpd.cadastro.ciclo.memoria.model.CategoriaMemoria;
import br.com.mfap.sgpd.cadastro.ciclo.memoria.model.Memoria;
import br.com.mfap.sgpd.cadastro.ciclo.memoria.model.TipoMemoria;
import br.com.mfap.sgpd.cadastro.ciclo.model.CoordenadorCiclo;
import br.com.mfap.sgpd.prj.pessoa.model.PrjPessoa;
import br.com.mfap.sgpd.template.GenericAction;

@Local
public interface CicloAction extends GenericAction {
	HashMap getHmDate();
	void setHmDate(HashMap hmDate);
	
	PrjPessoa getPessoaLov();
	void setPessoaLov(PrjPessoa pessoaLov);
	
	java.util.Date getDataDeCoordenador();
	void setDataDeCoordenador(java.util.Date dataDeCoordenador);

	java.util.Date getDataAteCoordenador();
	void setDataAteCoordenador(java.util.Date dataAteCoordenador);
	
	List<TipoMemoria> getTipoMemoriaAll();
	List<CategoriaMemoria> getCategoriaMemoriaAll();
	HashMap<Integer, List<Memoria>> getMemoriaByTipo();
	TipoMemoria getTipoMemoriaById(Integer id);
	List<CategoriaMemoria> getCategoriaMemoriaByTipo(TipoMemoria tipoMemoria);
	
	CoordenadorCiclo getCoordenador();
	List<CoordenadorCiclo> getCoordenadorHistoricoList();
	
	String editCoordAtual();
	String backCoord();
	String changeCoord();
	String saveChangeCoord();
	void selectCoordenador(ActionEvent evt);
	
	String test();
	
	void destroy();
}
