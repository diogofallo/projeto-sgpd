package br.com.mfap.sgpd.relatorio.ciclos_pd.model;

import java.util.Date;

public class RelatorioCiclosDados {
	private Date iniapurol;
	private Date fimapurol;
	private Date inioficial;
	private Date fimoficial;
	private double percpd;
	private double percee;
	private double percfndct;
	private double percepe;
	private String database;
	private String ciclo;
	
	private String nome;
	private String cpf;
	private Date nascimento;
	private Date dataini;
	private Date datafim;
	
	private Date datasub1;
	private String protsub1;
	private Date datasub2;
	private String protsub2;
	private Date datadesp;
	private String despnumero;
	
	private int proprecint;
	private int proprecext;
	private int propaproint;
	private int propaproext;
	
	private int sub1envnov;
	private int sub1envand;
	private int sub1aprnov;
	private int sub1aprand;
	private int sub1repnov;
	private int sub1repand;
	private int sub1revnov;
	private int sub1revand;
	
	private int sub2envnov;
	private int sub2envand;
	private int sub2aprnov;
	private int sub2aprand;
	private int sub2repnov;
	private int sub2repand;

	private int execnov;
	private int execand;
	
	public RelatorioCiclosDados(Date iniapurol, Date fimapurol, Date inioficial,
			Date fimoficial, double percpd, double percee, double percfndct,
			double percepe, double total, String database, String ciclo,
			String nome, String cpf, Date nascimento, Date dataini,
			Date datafim, Date datasub1, String protsub1, Date datasub2,
			String protsub2, Date datadesp, String despnumero, int proprecint,
			int proprecext, int propaproint, int propaproext, int sub1envnov,
			int sub1envand, int sub1aprnov, int sub1aprand, int sub1repnov,
			int sub1repand, int sub1revnov, int sub1revand, int sub2envnov,
			int sub2envand, int sub2aprnov, int sub2aprand, int sub2repnov,
			int sub2repand, int execnov, int execand) {
		this.iniapurol = iniapurol;
		this.fimapurol = fimapurol;
		this.inioficial = inioficial;
		this.fimoficial = fimoficial;
		this.percpd = percpd;
		this.percee = percee;
		this.percfndct = percfndct;
		this.percepe = percepe;
		this.database = database;
		this.ciclo = ciclo;
		this.nome = nome;
		this.cpf = cpf;
		this.nascimento = nascimento;
		this.dataini = dataini;
		this.datafim = datafim;
		this.datasub1 = datasub1;
		this.protsub1 = protsub1;
		this.datasub2 = datasub2;
		this.protsub2 = protsub2;
		this.datadesp = datadesp;
		this.despnumero = despnumero;
		this.proprecint = proprecint;
		this.proprecext = proprecext;
		this.propaproint = propaproint;
		this.propaproext = propaproext;
		this.sub1envnov = sub1envnov;
		this.sub1envand = sub1envand;
		this.sub1aprnov = sub1aprnov;
		this.sub1aprand = sub1aprand;
		this.sub1repnov = sub1repnov;
		this.sub1repand = sub1repand;
		this.sub1revnov = sub1revnov;
		this.sub1revand = sub1revand;
		this.sub2envnov = sub2envnov;
		this.sub2envand = sub2envand;
		this.sub2aprnov = sub2aprnov;
		this.sub2aprand = sub2aprand;
		this.sub2repnov = sub2repnov;
		this.sub2repand = sub2repand;
		this.execnov = execnov;
		this.execand = execand;
	}
	public RelatorioCiclosDados() {
		super();
		this.iniapurol = null;
		this.fimapurol = null;
		this.inioficial = null;
		this.fimoficial = null;
		this.percpd = 0;
		this.percee = 0;
		this.percfndct = 0;
		this.percepe = 0;
		this.database = "";
		this.ciclo = "";
		this.nome = "";
		this.cpf = "";
		this.nascimento = null;
		this.dataini = null;
		this.datafim = null;
		this.datasub1 = null;
		this.protsub1 = "";
		this.datasub2 = null;
		this.protsub2 = "";
		this.datadesp = null;
		this.despnumero = "";
		this.proprecint = 0;
		this.proprecext = 0;
		this.propaproint = 0;
		this.propaproext = 0;
		this.sub1envnov = 0;
		this.sub1envand = 0;
		this.sub1aprnov = 0;
		this.sub1aprand = 0;
		this.sub1repnov = 0;
		this.sub1repand = 0;
		this.sub1revnov = 0;
		this.sub1revand = 0;
		this.sub2envnov = 0;
		this.sub2envand = 0;
		this.sub2aprnov = 0;
		this.sub2aprand = 0;
		this.sub2repnov = 0;
		this.sub2repand = 0;
		this.execnov = 0;
		this.execand = 0;
	}
	public Date getIniapurol() {
		return iniapurol;
	}
	public void setIniapurol(Date iniapurol) {
		this.iniapurol = iniapurol;
	}
	public Date getFimapurol() {
		return fimapurol;
	}
	public void setFimapurol(Date fimapurol) {
		this.fimapurol = fimapurol;
	}
	public Date getInioficial() {
		return inioficial;
	}
	public void setInioficial(Date inioficial) {
		this.inioficial = inioficial;
	}
	public Date getFimoficial() {
		return fimoficial;
	}
	public void setFimoficial(Date fimoficial) {
		this.fimoficial = fimoficial;
	}
	public double getPercpd() {
		return percpd;
	}
	public void setPercpd(double percpd) {
		this.percpd = percpd;
	}
	public double getPercee() {
		return percee;
	}
	public void setPercee(double percee) {
		this.percee = percee;
	}
	public double getPercfndct() {
		return percfndct;
	}
	public void setPercfndct(double percfndct) {
		this.percfndct = percfndct;
	}
	public double getPercepe() {
		return percepe;
	}
	public void setPercepe(double percepe) {
		this.percepe = percepe;
	}
	public String getDatabase() {
		return database;
	}
	public void setDatabase(String database) {
		this.database = database;
	}
	public String getCiclo() {
		return ciclo;
	}
	public void setCiclo(String ciclo) {
		this.ciclo = ciclo;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getCpf() {
		return cpf;
	}
	public void setCpf(String cpf) {
		this.cpf = cpf;
	}
	public Date getNascimento() {
		return nascimento;
	}
	public void setNascimento(Date nascimento) {
		this.nascimento = nascimento;
	}
	public Date getDataini() {
		return dataini;
	}
	public void setDataini(Date dataini) {
		this.dataini = dataini;
	}
	public Date getDatafim() {
		return datafim;
	}
	public void setDatafim(Date datafim) {
		this.datafim = datafim;
	}
	public Date getDatasub1() {
		return datasub1;
	}
	public void setDatasub1(Date datasub1) {
		this.datasub1 = datasub1;
	}
	public String getProtsub1() {
		return protsub1;
	}
	public void setProtsub1(String protsub1) {
		this.protsub1 = protsub1;
	}
	public Date getDatasub2() {
		return datasub2;
	}
	public void setDatasub2(Date datasub2) {
		this.datasub2 = datasub2;
	}
	public String getProtsub2() {
		return protsub2;
	}
	public void setProtsub2(String protsub2) {
		this.protsub2 = protsub2;
	}
	public Date getDatadesp() {
		return datadesp;
	}
	public void setDatadesp(Date datadesp) {
		this.datadesp = datadesp;
	}
	public String getDespnumero() {
		return despnumero;
	}
	public void setDespnumero(String despnumero) {
		this.despnumero = despnumero;
	}
	public int getProprecint() {
		return proprecint;
	}
	public void setProprecint(int proprecint) {
		this.proprecint = proprecint;
	}
	public int getProprecext() {
		return proprecext;
	}
	public void setProprecext(int proprecext) {
		this.proprecext = proprecext;
	}
	public int getPropaproint() {
		return propaproint;
	}
	public void setPropaproint(int propaproint) {
		this.propaproint = propaproint;
	}
	public int getPropaproext() {
		return propaproext;
	}
	public void setPropaproext(int propaproext) {
		this.propaproext = propaproext;
	}
	public int getSub1envnov() {
		return sub1envnov;
	}
	public void setSub1envnov(int sub1envnov) {
		this.sub1envnov = sub1envnov;
	}
	public int getSub1envand() {
		return sub1envand;
	}
	public void setSub1envand(int sub1envand) {
		this.sub1envand = sub1envand;
	}
	public int getSub1aprnov() {
		return sub1aprnov;
	}
	public void setSub1aprnov(int sub1aprnov) {
		this.sub1aprnov = sub1aprnov;
	}
	public int getSub1aprand() {
		return sub1aprand;
	}
	public void setSub1aprand(int sub1aprand) {
		this.sub1aprand = sub1aprand;
	}
	public int getSub1repnov() {
		return sub1repnov;
	}
	public void setSub1repnov(int sub1repnov) {
		this.sub1repnov = sub1repnov;
	}
	public int getSub1repand() {
		return sub1repand;
	}
	public void setSub1repand(int sub1repand) {
		this.sub1repand = sub1repand;
	}
	public int getSub1revnov() {
		return sub1revnov;
	}
	public void setSub1revnov(int sub1revnov) {
		this.sub1revnov = sub1revnov;
	}
	public int getSub1revand() {
		return sub1revand;
	}
	public void setSub1revand(int sub1revand) {
		this.sub1revand = sub1revand;
	}
	public int getSub2envnov() {
		return sub2envnov;
	}
	public void setSub2envnov(int sub2envnov) {
		this.sub2envnov = sub2envnov;
	}
	public int getSub2envand() {
		return sub2envand;
	}
	public void setSub2envand(int sub2envand) {
		this.sub2envand = sub2envand;
	}
	public int getSub2aprnov() {
		return sub2aprnov;
	}
	public void setSub2aprnov(int sub2aprnov) {
		this.sub2aprnov = sub2aprnov;
	}
	public int getSub2aprand() {
		return sub2aprand;
	}
	public void setSub2aprand(int sub2aprand) {
		this.sub2aprand = sub2aprand;
	}
	public int getSub2repnov() {
		return sub2repnov;
	}
	public void setSub2repnov(int sub2repnov) {
		this.sub2repnov = sub2repnov;
	}
	public int getSub2repand() {
		return sub2repand;
	}
	public void setSub2repand(int sub2repand) {
		this.sub2repand = sub2repand;
	}
	public int getExecnov() {
		return execnov;
	}
	public void setExecnov(int execnov) {
		this.execnov = execnov;
	}
	public int getExecand() {
		return execand;
	}
	public void setExecand(int execand) {
		this.execand = execand;
	}


}
