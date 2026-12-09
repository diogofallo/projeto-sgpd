package br.com.mfap.sgpd.grupopermissao.facade;

import javax.ejb.Local;

import br.com.mfap.sgpd.grupo.model.Grupo;
import br.com.mfap.sgpd.grupopermissao.model.GrupoPermissao;
import br.com.mfap.sgpd.menu.model.Menu;
import br.com.mfap.sgpd.template.GenericFacade;

@Local
public interface GrupoPermissaoFacade extends GenericFacade<GrupoPermissao> {
	GrupoPermissao findGrupoPermissao(Grupo grupo, Menu menu);
}
