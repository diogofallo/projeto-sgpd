package br.com.mfap.sgpd.util;

import java.util.Comparator;

import br.com.mfap.sgpd.cadastro.ciclo.memoria.model.Memoria;
import br.com.mfap.sgpd.cadastro.ciclo.model.Ciclo;
import br.com.mfap.sgpd.cadastro.ciclo.model.CoordenadorCiclo;
import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjEtapaProjeto;

public class ComparatorFactory {
	public static Comparator<Memoria> memoria() {
		return new Comparator<Memoria>(){
			public int compare(Memoria o1, Memoria o2) {
				int i = o1.getData().compareTo(o2.getData());
				if(i == 0) {
					return o1.getTitulo().compareTo(o2.getTitulo());
				}
				
				return i;
			}
		};
	}
	
	public static Comparator<CoordenadorCiclo> coordenadorCiclo() {
		return new Comparator<CoordenadorCiclo>() {
			public int compare(CoordenadorCiclo o1, CoordenadorCiclo o2) {
				if(o1.getDataInicio() == null && o2.getDataInicio() == null)
					return o1.getPessoa().getNome().compareTo(o2.getPessoa().getNome());
				
				if(o1.getDataInicio() == null) 
					return 1;
					
				if(o2.getDataInicio() == null)
					return -1;
				
				if(o1.getDataInicio().compareTo(o2.getDataInicio()) == 0)
					return o1.getPessoa().getNome().compareTo(o2.getPessoa().getNome());
				
				return o1.getDataInicio().compareTo(o2.getDataInicio()); 
			}
		};
	}
	
	public static Comparator<PrjEtapaProjeto> prjEtapaProjeto() {
		return new Comparator<PrjEtapaProjeto>() {
			public int compare(PrjEtapaProjeto o1, PrjEtapaProjeto o2) {
				return o1.getNumeroEtapa().compareTo(o2.getNumeroEtapa());
			}
		};
	}
	
	public static Comparator<Ciclo> ciclo() {
		return new Comparator<Ciclo>() {
			public int compare(Ciclo o1, Ciclo o2) {
				return o1.getDataBase().compareTo(o2.getDataBase());
			}
		};
	}
}
