package br.com.mfap.sgpd.prj.municipio.action;

import java.util.List;

import javax.ejb.Local;

import br.com.mfap.sgpd.prj.municipio.model.PrjMunicipio;
import br.com.mfap.sgpd.prj.municipio.model.PrjPais;
import br.com.mfap.sgpd.prj.municipio.model.PrjUf;

@Local
public interface PrjMunicipioAction {
	List<PrjMunicipio> getMunicipioList();
	List<PrjUf> getUfList();
	List<PrjPais> getPaisList();
}
