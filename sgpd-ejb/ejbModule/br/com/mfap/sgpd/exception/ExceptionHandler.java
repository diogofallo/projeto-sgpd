package br.com.mfap.sgpd.exception;

import javax.faces.application.FacesMessage;

import org.jboss.seam.annotations.In;
import org.jboss.seam.annotations.Name;
import org.jboss.seam.core.FacesMessages;

@Name("exceptionHandler")
public class ExceptionHandler {
	public enum Event {
		INSERT,
		UPDATE,
		DELETE
	};
	
	@In
	private FacesMessages facesMessages;
	
	public ExceptionHandler() { }
	
	public Exception handle(Exception e, Event event) {
		facesMessages.clear();
		String message = null;
		
		Throwable t = findException(e, "org.hibernate.exception.ConstraintViolationException");
		if(t == null)
			t = findException(e, "org.hibernate.NonUniqueObjectException");
		
		if(t != null) {
			if(event == Event.INSERT) {
				message = "Erro ao inserir registro, verifique se já existe um registro com estes valores";
			} else if(event == Event.UPDATE) {
				message = "Erro ao atualizar registro, verifique se já existe um registro com estes valores";
			} else if(event == Event.DELETE) {
				message = "Erro remover registro, verifique se este registro possui alguma dependencia ou associação";
			}
		} else {
			t = findException(e, "java.sql.BatchUpdateException");
			if(t != null) {
				message = "Erro ao efetuar atualização dos dados";
				facesMessages.add(FacesMessage.SEVERITY_ERROR, t.getMessage());
			} else {
				message = e.getMessage();
			}
		}
		
		return new DatabaseException(message);
	}
	
	private Throwable findException(Exception e, String clazz) {
		Throwable t = e;
		while(t != null) {
			if(t.getClass().getName().equals(clazz)) {
				return t;
			}
			t = t.getCause();
		}
		
		return null;
	}
}
