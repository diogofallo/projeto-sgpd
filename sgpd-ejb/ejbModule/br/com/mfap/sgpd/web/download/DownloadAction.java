package br.com.mfap.sgpd.web.download;

import java.io.OutputStream;

import javax.faces.context.FacesContext;
import javax.faces.event.ActionEvent;
import javax.persistence.EntityManager;
import javax.servlet.http.HttpServletResponse;

import org.jboss.seam.ScopeType;
import org.jboss.seam.annotations.In;
import org.jboss.seam.annotations.Name;
import org.jboss.seam.annotations.Scope;

import br.com.mfap.sgpd.login.action.Login;
import br.com.mfap.sgpd.util.Utilits;

@Name("download") @Scope(ScopeType.CONVERSATION)
public class DownloadAction {
	@In
	private EntityManager em;
	
	@In(scope=ScopeType.SESSION)
	private Login login;
	 
	public void downloadListener(ActionEvent evt) throws Exception {
		String clazz = (String) Utilits.findParamByName(evt.getComponent(), "class");
		String method = (String) Utilits.findParamByName(evt.getComponent(), "method");
		Object id = (Object) Utilits.findParamByName(evt.getComponent(), "id");
		String fileName = (String) Utilits.findParamByName(evt.getComponent(), "fileName");
		
		if(clazz != null && !clazz.equals("") && method != null && !method.equals("") && id != null && !id.equals("") && login.isLoggedIn()) {
			Object o = em.find(Class.forName(clazz), id);
			
			if(o != null) {
				byte[] data = (byte[]) o.getClass().getMethod("get" + method.toUpperCase().charAt(0) + method.substring(1)).invoke(o);
				
				HttpServletResponse response = (HttpServletResponse) FacesContext.getCurrentInstance().getExternalContext().getResponse();
				response.setContentType("application/octet-stream");
				response.setHeader("Content-Disposition", "attachment;filename=" + fileName); 
				response.setContentLength(data.length);
				
				OutputStream out = response.getOutputStream();
				out.write(data);
				out.flush();
				out.close();
			}
		}
		
		FacesContext.getCurrentInstance().responseComplete();
	}
}
