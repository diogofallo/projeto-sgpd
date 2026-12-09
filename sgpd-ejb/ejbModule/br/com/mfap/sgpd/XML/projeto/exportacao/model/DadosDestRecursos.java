package br.com.mfap.sgpd.XML.projeto.exportacao.model;

import java.util.ArrayList;
import java.util.List;

public class DadosDestRecursos {
	private String sCNPJ;
	public String getCNPJ() { return sCNPJ; }
	public void setCNPJ(String sCNPJ) { this.sCNPJ = sCNPJ; }	
	
	List<DadosCusto> Custo;
	public List<DadosCusto> getCusto() { return Custo; }
	public void setCusto(List<DadosCusto> Custo) { this.Custo = Custo; }

	public DadosDestRecursos(){
		sCNPJ = "";
		Custo = new ArrayList<DadosCusto>();
	}
}
