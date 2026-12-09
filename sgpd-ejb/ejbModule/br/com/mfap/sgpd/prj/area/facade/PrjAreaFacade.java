package br.com.mfap.sgpd.prj.area.facade;

import java.util.List;

import javax.ejb.Local;

import br.com.mfap.sgpd.prj.area.model.PrjArea;

@Local
public interface PrjAreaFacade {
	public List<PrjArea> findAreasPai();
}
