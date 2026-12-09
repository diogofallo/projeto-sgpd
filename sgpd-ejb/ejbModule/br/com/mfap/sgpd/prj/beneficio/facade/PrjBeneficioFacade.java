package br.com.mfap.sgpd.prj.beneficio.facade;

import java.util.List;

import javax.ejb.Local;

import br.com.mfap.sgpd.prj.beneficio.model.PrjBeneficio;
import br.com.mfap.sgpd.prj.beneficio.model.PrjProjetoBeneficio;
import br.com.mfap.sgpd.prj.beneficio.model.PrjTipoBeneficio;
import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;

@Local
public interface PrjBeneficioFacade {
	List<PrjTipoBeneficio> findTipoBeneficio();
	
	List<PrjBeneficio> findBeneficioByTipo(PrjTipoBeneficio tipoBeneficio);
	
	List<PrjProjetoBeneficio> findProjetoBeneficio(PrjTipoBeneficio tipoBeneficio, PrjProjeto projeto);
	
	PrjProjetoBeneficio findProjetoBeneficio(PrjBeneficio beneficio, PrjProjeto projeto);
}
