package br.com.mfap.sgpd.prj.cronogramafisico.facade;

import java.util.List;

import javax.ejb.Local;

import br.com.mfap.sgpd.cadastro.ciclo.model.Ciclo;
import br.com.mfap.sgpd.cadastro.cicloprojeto.model.CicloProjeto;
import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjCicloProjeto;
import br.com.mfap.sgpd.template.GenericFacade;

@Local
public interface PrjCicloProjetoFacade extends GenericFacade<PrjCicloProjeto>{
	public List<Ciclo> getCicloProjetoNotInCicloProjeto(PrjCicloProjeto prjCicloProjeto);
	public void insertCicloProjeto(CicloProjeto cicloProjeto);	
	public void updateCicloProjeto(CicloProjeto cicloProjeto);
	public void deleteCicloProjeto(CicloProjeto bean) throws Exception;
}
