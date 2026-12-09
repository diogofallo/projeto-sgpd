/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.mfap.sgpd.XML.projeto.interesse.action;



import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.ArrayList;
import enove.BancoDados;
import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.event.PhaseEvent;
import javax.faces.event.ValueChangeEvent;

import br.com.mfap.sgpd.XML.gestao.programa.programaped.model.ProgramaPedModel;
import br.com.mfap.sgpd.XML.projeto.interesse.facade.ProjetoInteresseDAO;
import br.com.mfap.sgpd.XML.projeto.interesse.model.ProjetosModel;
import java.util.Date;
/**
 *
 * @author pedropaulo
 */
public class ProjetoInteresseBean {

	private boolean existeProjetos;
	private List<ProjetosModel> projetos;
	private ProjetosModel camposModel;
	private ProjetoInteresseDAO camposDAO;
	private int numAneelLabel;
	private String nomeLabel;
	private boolean btSalvar;
	private boolean lDesativado;
	private boolean visivelBtVoltar;
	private boolean visivelBtCancelar;
	private String msgErro;
	private String strBtAcao;
	private boolean btAcao;
	private int interesseAtual;
	

	public ProjetoInteresseBean() {
		camposDAO = new ProjetoInteresseDAO();
		this.camposModel = new ProjetosModel();


		strBtAcao = "edit.button.cancelar";
		btAcao = false;
		btSalvar = true;

		lDesativado = true;		
		this.camposModel = null;
		
	}

	public String getStrBtAcao() {
		return strBtAcao;
	}
	
	public void setStrBtAcao(String strBtAcao) {
		this.strBtAcao = strBtAcao;
	}

	public boolean isBtAcao() {
		return btAcao;
	}

	public void setBtAcao(boolean btAcao) {
		this.btAcao = btAcao;
	}
	
	public boolean isVisivelBtCancelar() {
		return visivelBtCancelar;
	}

	public void setVisivelBtCancelar(boolean visivelBtCancelar) {
		this.visivelBtCancelar = visivelBtCancelar;
	}

	public void setVisivelBtVoltar(boolean visivelBtVoltar) {
		this.visivelBtVoltar = visivelBtVoltar;
	}

	public boolean isVisivelBtVoltar() { 
		return visivelBtVoltar; 
	}

	public void setVisivel(boolean visivelBtVoltar) {
		this.visivelBtVoltar = visivelBtVoltar; 
	}

	public ProjetosModel getCamposModel() {
		return camposModel;
	}

	public void setCamposModel(ProjetosModel camposModel) {
		this.camposModel = camposModel;
	}

	public boolean isExisteProjetos() {
		return existeProjetos;
	}

	public void setExisteProjetos(boolean existeProjetos) {
		this.existeProjetos = existeProjetos;
	}

	public List<ProjetosModel> getProjetos() {
		return projetos;
	}

	public void setProjetos(List<ProjetosModel> projetos) {
		this.projetos = projetos;
	}

	public String getNomeLabel() {
		return nomeLabel;
	}

	public void setNomeLabel(String nomeLabel) {
		this.nomeLabel = nomeLabel;
	}

	public String getNumAneelLabel() {
		if (numAneelLabel == 0) {
			return "";
		} else {
			return String.valueOf(numAneelLabel);
		}
	}

	public void setBtSalvar(boolean btSalvar) {
		this.btSalvar = btSalvar;
	}

	public boolean isBtSalvar() {
		return btSalvar;
	}

	public boolean isDesativado() {
		return lDesativado;
	}

	public void setDesativado(boolean lDesativado) {
		this.lDesativado = lDesativado;
	}

	public String getMsgErro() {
		return msgErro;
	}

	public void setMsgErro(String msgErro) {
		this.msgErro = msgErro;
	}

	public ProjetoInteresseDAO getCamposDAO() {
		return camposDAO;
	}

	public void setCamposDAO(ProjetoInteresseDAO camposDAO) {
		this.camposDAO = camposDAO;
	}

	public boolean isLDesativado() {
		return lDesativado;
	}

	public void setLDesativado(boolean lDesativado) {
		this.lDesativado = lDesativado;
	}

	public void setNumAneelLabel(int numAneelLabel) {
		this.numAneelLabel = numAneelLabel;
	}

	public int getInteresseAtual() {
		return interesseAtual;
	}

	public void setInteresseAtual(int interesseAtual) {
		this.interesseAtual = interesseAtual;
	}


	//============================================================
	public void inicializaFind(PhaseEvent event) {

		if (event.getPhaseId() == javax.faces.event.PhaseId.RENDER_RESPONSE) {
			if (!event.getFacesContext().getRenderKit().getResponseStateManager().isPostback(event.getFacesContext())) {
				clearViewFind();
			}
		}
	}
	
	private void clearViewFind() {
		
		// Campos		
		camposDAO.setComboBoxFiltrar(1);
		camposDAO.setStringBuscaNome("");	
		camposDAO.setStringBuscaTitulo("");	
		
		//Modelos
		projetos = null;
		projetos = new ArrayList<ProjetosModel>();
		camposModel = null;
		
	}

	
		public String salvaProjetoInteresseBean() {
		if (this.mtValidaCampos()) {
			if (this.salvaInteresseProjeto()) {
				this.cancelaProjetoInteresseBean();
				enove.Util.addMessageInfo("Dados gravados");
				
			} else {				
				msgErro = "Erro ao salvar os dados";
				enove.Util.addMessage(msgErro);
			}

		}
		return null;
		}

		public String alteraProjetoInteresseBean() {

			lDesativado = false;
			btSalvar = false;
			btAcao = false;

			return null;
		}

		public String cancelaProjetoInteresseBean() {

			camposDAO.setStatus("");
			strBtAcao = "edit.button.voltar";
			lDesativado = true;
			btSalvar = true;
			btAcao = false;
			msgErro = "";

			return "cad-projetointeresse-find";
		}

		public String FiltraListProjetos() {

			projetos = (List<ProjetosModel>)camposDAO.listarProjetos().clone();

			camposDAO.setStringBuscaNome("");
			camposDAO.setStringBuscaTitulo("");
			return null;
		}

		public boolean mtValidaCampos() {
			boolean lRetorno = true;
			msgErro = "";
			if (camposModel.getInteresse() == 2) {

				msgErro += "Opção de Interesse em branco";
				lRetorno = false;
			}

			return lRetorno;
		}

		private boolean salvaInteresseProjeto() {

			boolean lRetorno = true; 


			lRetorno = camposDAO.mtAlterarInteresseProjeto(camposModel);

			if (lRetorno == true) {

				camposDAO.setStringBuscaNome("");
				camposDAO.setStringBuscaTitulo("");
				projetos = camposDAO.listarProjetos();
			}

			return lRetorno;

		}
		//======================================================== EditToolBar
		public void select() { }

		public String add() {      

			return null;
		}

		public String delete() { 

			return null;
		}

		public String view() { 
			
			strBtAcao = "edit.button.voltar";
			lDesativado = true;
			btSalvar = true;
			btAcao = false;

			return "cad-projetointeresse-edit";
		}

		public String edit() {

			strBtAcao = "edit.button.cancelar";
			lDesativado = false;
			btSalvar = false;
			btAcao = false;

			return "cad-projetointeresse-edit";
		}

}
