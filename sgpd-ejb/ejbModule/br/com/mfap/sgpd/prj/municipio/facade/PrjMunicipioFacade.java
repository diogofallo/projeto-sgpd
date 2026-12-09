package br.com.mfap.sgpd.prj.municipio.facade;

import java.util.List;

import javax.ejb.Local;

import br.com.mfap.sgpd.prj.municipio.model.PrjMunicipio;
import br.com.mfap.sgpd.prj.municipio.model.PrjPais;
import br.com.mfap.sgpd.prj.municipio.model.PrjUf;

@Local
public interface PrjMunicipioFacade {
	List<PrjMunicipio> getMunicipioList();
	List<PrjUf> getUfList();
	List<PrjPais> getPaisList();
}
