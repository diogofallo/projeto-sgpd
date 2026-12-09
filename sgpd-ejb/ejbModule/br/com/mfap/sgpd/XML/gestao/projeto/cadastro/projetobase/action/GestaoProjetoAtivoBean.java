package br.com.mfap.sgpd.XML.gestao.projeto.cadastro.projetobase.action;

import br.com.mfap.sgpd.XML.gestao.projeto.cadastro.projetobase.model.GestaoProjetoModel;

public class GestaoProjetoAtivoBean {

	private GestaoProjetoModel ativo;
	public GestaoProjetoAtivoBean () {
		
	}
	public GestaoProjetoModel getAtivo() {
		return ativo;
	}
	public void setAtivo(GestaoProjetoModel ativo) {
		this.ativo = ativo;
	}
}
