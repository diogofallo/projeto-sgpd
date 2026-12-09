package br.com.mfap.sgpd.usuario.facade;

import java.util.List;

import javax.ejb.Local;

import br.com.mfap.sgpd.template.GenericFacade;
import br.com.mfap.sgpd.usuario.model.Usuario;

@Local
public interface UsuarioFacade extends GenericFacade<Usuario> {
	List<Usuario> findByNomeAndUsername(String nome, String username);
}
