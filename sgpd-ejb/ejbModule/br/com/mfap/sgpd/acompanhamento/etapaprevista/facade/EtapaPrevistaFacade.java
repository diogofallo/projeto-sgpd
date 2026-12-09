package br.com.mfap.sgpd.acompanhamento.etapaprevista.facade;

import javax.ejb.Local;

import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjCronogramaFisico;
import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjEtapaProjeto;
import br.com.mfap.sgpd.template.GenericFacade;

@Local
public interface EtapaPrevistaFacade extends GenericFacade<PrjCronogramaFisico> {
	PrjCronogramaFisico findCronograma(PrjEtapaProjeto etapa, Integer mes);
}
