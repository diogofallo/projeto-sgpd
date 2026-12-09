package br.com.mfap.sgpd.prj.core.upload.action;

import java.util.List;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.faces.application.FacesMessage;

import org.jboss.seam.annotations.In;
import org.jboss.seam.annotations.Name;
import org.jboss.seam.core.Conversation;
import org.jboss.seam.core.FacesMessages;

import br.com.mfap.sgpd.prj.core.upload.facade.PrjFacade;
import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;

@Stateless @Name("prj.upload")
public class PrjUploadBean implements PrjUpload {
	@In
	private FacesMessages facesMessages;
	
	@EJB
	private PrjFacade facade;
	
	private byte[] data;
	private String nome;
	
	public PrjUploadBean() { }
	
	public byte[] getData() { return data; }
	public void setData(byte[] data) { this.data = data; }
	
	public String getNome() { return nome; }
	public void setNome(String nome) { this.nome = nome; }

	public String upload() throws Exception {
			if(data == null) {
				facesMessages.add(FacesMessage.SEVERITY_ERROR, "Nenhum arquivo foi selecionado");
				return null;
			} else {
				List<PrjProjeto> projeto = facade.findByNome(nome);
				if (projeto != null) {
					if (!projeto.isEmpty()) {	
						facesMessages.add(FacesMessage.SEVERITY_ERROR, "Já existe um projeto cadastrado com este nome");
						return null;
					}
				}
				facade.process(nome, data);
				facesMessages.add("Importação feita com sucesso");
				nome = null;
				Conversation.instance().end();
				return "amd-upload_prj-result";
			}
	}
}
