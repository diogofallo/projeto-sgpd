package br.com.mfap.sgpd.XML.gestao.projeto.exportacao.model;

public class DadosEquipe {
	private String sNomeMb;
	private String sCpfMb;

	public String getSNomeMb() {
		return sNomeMb;
	}

	public void setSNomeMb(String nomeMb) {
		sNomeMb = nomeMb;
	}

	public String getSCpfMb() {
		return sCpfMb;
	}

	public void setSCpfMb(String cpfMb) {
		sCpfMb = cpfMb;
	}

	public DadosEquipe() {
		sNomeMb = "";
		sCpfMb = "";
	}
}
