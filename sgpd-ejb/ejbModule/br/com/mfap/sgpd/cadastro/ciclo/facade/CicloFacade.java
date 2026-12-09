package br.com.mfap.sgpd.cadastro.ciclo.facade;

import java.sql.Date;
import java.util.List;

import javax.ejb.Local;

import br.com.mfap.sgpd.cadastro.ciclo.memoria.model.CategoriaMemoria;
import br.com.mfap.sgpd.cadastro.ciclo.memoria.model.TipoMemoria;
import br.com.mfap.sgpd.cadastro.ciclo.model.Ciclo;
import br.com.mfap.sgpd.template.GenericFacade;

@Local
public interface CicloFacade extends GenericFacade<Ciclo> {
	List<Ciclo> findBySigla(String sigla);
	
	List<TipoMemoria> findTipoMemoriaAll();
	List<CategoriaMemoria> findCategodiraMemoriaAll();
	Number countByDate(Date date);
	
	TipoMemoria findTipoMemoriaByPk(Integer id);
	List<CategoriaMemoria> findCategodiraMemoriaByTipo(TipoMemoria tipoMemoria);
	
	
	/**
	 * Descobre se uma sigla de ciclo está disponível para uso.
	 *  
	 * @param siglaCiclo Sigla de ciclo que precisa ser testada.
	 * @return true se a sigla puder ser utilizada.
	 */
	boolean isSiglaDisponivel(String siglaCiclo);
	
	void destroy();
}
