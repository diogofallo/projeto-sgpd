package br.com.mfap.sgpd.prj.cronogramafisico.action;

import java.util.HashMap;
import java.util.List;

import javax.ejb.Local;

@Local
public interface PrjCronogramaFisicoAction {
	List<HashMap> getHmCronogramaList();
}
