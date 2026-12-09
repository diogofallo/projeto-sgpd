package br.com.mfap.sgpd.XML.projeto.exportacao.model;

import java.util.ArrayList;
import java.util.List;

public class DadosRecursoEmpresa {
	private String sCodEmpresa;
	public String getCodEmpresa() { return sCodEmpresa; }
	public void setCodEmpresa(String sCodEmpresa) { this.sCodEmpresa = sCodEmpresa; }	
	
	List<DadosDestRecursos> DestRecursosExec;
	public List<DadosDestRecursos> getDestRecursosExec() { return DestRecursosExec; }
	public void setDestRecursosExec(List<DadosDestRecursos> DestRecursosExec) { this.DestRecursosExec = DestRecursosExec; }

	List<DadosDestRecursos> DestRecursosEmp;
	public List<DadosDestRecursos> getDestRecursosEmp() { return DestRecursosEmp; }
	public void setDestRecursosEmp(List<DadosDestRecursos> DestRecursosEmp) { this.DestRecursosEmp = DestRecursosEmp; }

	public DadosRecursoEmpresa(){
		sCodEmpresa = "";
		DestRecursosExec = new ArrayList<DadosDestRecursos>();
		DestRecursosEmp = new ArrayList<DadosDestRecursos>();
	}
}
