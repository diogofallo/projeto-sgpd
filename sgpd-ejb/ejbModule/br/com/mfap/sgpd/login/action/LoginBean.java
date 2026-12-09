package br.com.mfap.sgpd.login.action;

import java.util.Locale;

import javax.ejb.Remove;
import javax.ejb.Stateful;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.jboss.seam.Component;
import org.jboss.seam.ScopeType;
import org.jboss.seam.Seam;
import org.jboss.seam.annotations.Destroy;
import org.jboss.seam.annotations.In;
import org.jboss.seam.annotations.Name;
import org.jboss.seam.annotations.Out;
import org.jboss.seam.annotations.Scope;
import org.jboss.seam.core.FacesMessages;
import org.jboss.seam.security.Identity;

import enove.Util;
import br.com.mfap.sgpd.menu.action.MenuAction;
import br.com.mfap.sgpd.usuario.model.Usuario;
import br.com.mfap.sgpd.util.Crypto;

@Stateful
@Name("login") @Scope(ScopeType.SESSION)
public class LoginBean implements Login {
	@PersistenceContext
	private EntityManager em;
	
	@In
	private FacesMessages facesMessages;
	
	@In
	private Identity identity;
	
	@In(required=false, scope=ScopeType.SESSION) @Out(required=false, scope=ScopeType.SESSION)
	private Usuario usuario;

	
	private String user;
	private String pass;
	private boolean loggedIn;
	
	
	public String getUser() { return user; }
	public void setUser(String user) { this.user = user; }

	public String getPass() { return pass; }
	public void setPass(String pass) { this.pass = pass; }

	public boolean isLoggedIn() { return loggedIn; }
	
	public Locale getLoggedLocale() {
		if(usuario == null || usuario.getIdioma() == null) {
			return Locale.getDefault();
		} else {
			return usuario.getIdioma().getLocale();
		}
	}

	public String login() {
		try {
			Query q = em.createQuery("SELECT u FROM Usuario u WHERE u.username = :user AND u.password = :pass");
			q.setParameter("user", user);
			q.setParameter("pass", Crypto.toMD5(pass));
			
			usuario = (Usuario) q.getSingleResult();
			loggedIn = true;
			MenuAction m = (MenuAction) Component.getInstance("menuAction");
			m.actionDeselectMenu();
			
			identity.setUsername(usuario.getUsername());
			identity.setPassword(usuario.getPassword());
			Util.setUsuarioAtivo(usuario.getUsername());
			
			return identity.login();
		} catch(Exception e) {
			e.printStackTrace();
			facesMessages.addFromResourceBundle("login.fail");
			
			usuario = null;
			loggedIn = false;
			return "";
		}
	}
	
	public void logout() {
		identity.logout();
		Seam.invalidateSession();
	}

	@Destroy @Remove
	public void destroy() { }
}
