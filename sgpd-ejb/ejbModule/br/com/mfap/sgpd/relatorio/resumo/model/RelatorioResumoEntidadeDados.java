package br.com.mfap.sgpd.relatorio.resumo.model;

import java.util.Date;

public class RelatorioResumoEntidadeDados {
	private String entidadetipo;
	private String entidade;
	private double previsto;
	private String ciclo;
	private String nprojeto;
	private String ncontrato;
	private String odi;
	private String ods;
	private String cci;
	private String ccd;
	private Date iniprevisto;
	private Date fimprevisto;
	private Date inireal;
	private Date fimreal;
	public RelatorioResumoEntidadeDados(String entidadetipo, String entidade,
			double previsto, String ciclo, String nprojeto, String ncontrato,
			String odi, String ods, String cci, String ccd, Date iniprevisto,
			Date fimprevisto, Date inireal, Date fimreal) {
		this.entidadetipo = entidadetipo;
		this.entidade = entidade;
		this.previsto = previsto;
		this.ciclo = ciclo;
		this.nprojeto = nprojeto;
		this.ncontrato = ncontrato;
		this.odi = odi;
		this.ods = ods;
		this.cci = cci;
		this.ccd = ccd;
		this.iniprevisto = iniprevisto;
		this.fimprevisto = fimprevisto;
		this.inireal = inireal;
		this.fimreal = fimreal;
	}
	public RelatorioResumoEntidadeDados() {
		this.entidadetipo = "";
		this.entidade = "";
		this.previsto = 0;
		this.ciclo = "";
		this.nprojeto = "";
		this.ncontrato = "";
		this.odi = "";
		this.ods = "";
		this.cci = "";
		this.ccd = "";
		this.iniprevisto = null;
		this.fimprevisto = null;
		this.inireal = null;
		this.fimreal = null;
	}
	public String getEntidadetipo() {
		return entidadetipo;
	}
	public void setEntidadetipo(String entidadetipo) {
		this.entidadetipo = entidadetipo;
	}
	public String getEntidade() {
		return entidade;
	}
	public void setEntidade(String entidade) {
		this.entidade = entidade;
	}
	public double getPrevisto() {
		return previsto;
	}
	public void setPrevisto(double previsto) {
		this.previsto = previsto;
	}
	public String getCiclo() {
		return ciclo;
	}
	public void setCiclo(String ciclo) {
		this.ciclo = ciclo;
	}
	public String getNprojeto() {
		return nprojeto;
	}
	public void setNprojeto(String nprojeto) {
		this.nprojeto = nprojeto;
	}
	public String getNcontrato() {
		return ncontrato;
	}
	public void setNcontrato(String ncontrato) {
		this.ncontrato = ncontrato;
	}
	public String getOdi() {
		return odi;
	}
	public void setOdi(String odi) {
		this.odi = odi;
	}
	public String getOds() {
		return ods;
	}
	public void setOds(String ods) {
		this.ods = ods;
	}
	public String getCci() {
		return cci;
	}
	public void setCci(String cci) {
		this.cci = cci;
	}
	public String getCcd() {
		return ccd;
	}
	public void setCcd(String ccd) {
		this.ccd = ccd;
	}
	public Date getIniprevisto() {
		return iniprevisto;
	}
	public void setIniprevisto(Date iniprevisto) {
		this.iniprevisto = iniprevisto;
	}
	public Date getFimprevisto() {
		return fimprevisto;
	}
	public void setFimprevisto(Date fimprevisto) {
		this.fimprevisto = fimprevisto;
	}
	public Date getInireal() {
		return inireal;
	}
	public void setInireal(Date inireal) {
		this.inireal = inireal;
	}
	public Date getFimreal() {
		return fimreal;
	}
	public void setFimreal(Date fimreal) {
		this.fimreal = fimreal;
	}
	
}
