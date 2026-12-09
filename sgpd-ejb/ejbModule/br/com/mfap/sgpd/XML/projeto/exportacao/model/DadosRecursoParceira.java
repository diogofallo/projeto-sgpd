package br.com.mfap.sgpd.XML.projeto.exportacao.model;

import java.util.ArrayList;
import java.util.List;

public class DadosRecursoParceira {
	private String sCNPJParc;
	public String getCNPJParc() { return sCNPJParc; }
	public void setCNPJParc(String sCNPJParc) { this.sCNPJParc = sCNPJParc; }	
	
	List<DadosDestRecursos> DestRecursosExec;
	public List<DadosDestRecursos> getDestRecursosExec() { return DestRecursosExec; }
	public void setDestRecursosExec(List<DadosDestRecursos> DestRecursosExec) { this.DestRecursosExec = DestRecursosExec; }

	public DadosRecursoParceira(){
		sCNPJParc = "";
		DestRecursosExec = new ArrayList<DadosDestRecursos>();		
	}
}
