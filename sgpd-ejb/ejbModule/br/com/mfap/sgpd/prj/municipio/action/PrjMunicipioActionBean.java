package br.com.mfap.sgpd.prj.municipio.action;

import java.util.List;

import javax.ejb.EJB;
import javax.ejb.Stateless;

import org.jboss.seam.annotations.Name;

import br.com.mfap.sgpd.prj.municipio.facade.PrjMunicipioFacade;
import br.com.mfap.sgpd.prj.municipio.model.PrjMunicipio;
import br.com.mfap.sgpd.prj.municipio.model.PrjPais;
import br.com.mfap.sgpd.prj.municipio.model.PrjUf;

@Stateless @Name("prj.municipioAction")
public class PrjMunicipioActionBean implements PrjMunicipioAction {
	@EJB
	private PrjMunicipioFacade facade;
	
	public PrjMunicipioActionBean() { }
	
	public List<PrjMunicipio> getMunicipioList() {
		return facade.getMunicipioList();
	}
	
	public List<PrjUf> getUfList() {
		return facade.getUfList();
	}
	
	public List<PrjPais> getPaisList() {
		return facade.getPaisList();
	}
}
