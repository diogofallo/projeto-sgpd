/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.mfap.sgpd.XML.projeto.interesse.facade;

import enove.BancoDados;
import java.util.ArrayList;
import java.util.List;
import java.math.BigDecimal;
import java.text.Format;
import java.text.SimpleDateFormat;
import br.com.mfap.sgpd.XML.projeto.interesse.model.*;
import br.com.mfap.sgpd.usuario.model.Usuario;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import org.jboss.seam.Component;

/**
 *
 * @author pedropaulo
 */
public class ProjetoInteresseDAO {

    private String status;
    private BancoDados BD;
    private String stringBuscaNome;
    private String stringBuscaTitulo;    
    private boolean existeProjetos;
    private Format formatoData;
    private int interesseAtual;
    private int comboBoxFiltrar;

    public ProjetoInteresseDAO() {

        formatoData = new SimpleDateFormat("dd/MM/yyyy");

        stringBuscaNome = "";
        stringBuscaTitulo = "";
        status = "";
        comboBoxFiltrar = 1;

    }
    
    public String getStringBuscaNome() {
		return stringBuscaNome;
	}

	public void setStringBuscaNome(String stringBuscaNome) {
		this.stringBuscaNome = stringBuscaNome;
	}

	public String getStringBuscaTitulo() {
		return stringBuscaTitulo;
	}

	public void setStringBuscaTitulo(String stringBuscaTitulo) {
		this.stringBuscaTitulo = stringBuscaTitulo;
	}

	public BancoDados getBD() {
        return BD;
    }

    public void setBD(BancoDados BD) {
        this.BD = BD;
    }

    public boolean isExisteProjetos() {
        return existeProjetos;
    }

    public void setExisteProjetos(boolean existeProjetos) {
        this.existeProjetos = existeProjetos;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Format getFormatoData() {
        return formatoData;
    }

    public void setFormatoData(Format formatoData) {
        this.formatoData = formatoData;
    }

    public int getInteresseAtual() {
        return interesseAtual;
    }

    public void setInteresseAtual(int interesseAtual) {
        this.interesseAtual = interesseAtual;
    }

    public int getComboBoxFiltrar() {
        return comboBoxFiltrar;
    }

    public void setComboBoxFiltrar(int comboBoxFiltrar) {
        this.comboBoxFiltrar = comboBoxFiltrar;
    }
//==============================================================================    
	protected EntityManager getEM() {
		return (EntityManager) Component.getInstance("em");
	}
		
	public ArrayList<ProjetosModel> listarProjetos() {
		String sSQL;
		
		ArrayList<ProjetosModel> projetos = new ArrayList<ProjetosModel>();

		ProjetosModel tabela;
		EntityManager em = getEM();
		sSQL = "SELECT a.id, nvl(a.codigo_aneel, ''), a.nome,         " +
                "      a.titulo, nvl(b.interesse, 2) as interesse,    " +
                "      nvl(b.observacao, '')                          " +
                " FROM   prj_projeto a, prj_projeto_interesse b       " +
                " WHERE  a.xml = '1' and a.id = b.idprojeto (+)       " ;

            if (stringBuscaNome.length() > 0) {
            	sSQL += " and upper(a.nome) like " + enove.Util.QuotedStr("%" + stringBuscaNome.toUpperCase() + "%");
            }
 
            if (stringBuscaTitulo.length() > 0) {
            	sSQL += " and upper(a.titulo) like " + enove.Util.QuotedStr("%" + stringBuscaTitulo.toUpperCase() + "%");
            }
        

        if (comboBoxFiltrar == 2) {
        	sSQL += " and b.interesse is null";
        } else if (comboBoxFiltrar == 3) {
        	sSQL += " and b.interesse = 1";
        } else if (comboBoxFiltrar == 4) {
        	sSQL += " and b.interesse = 0";
        }
	

		try {
			Query q = em.createNativeQuery(sSQL);
			List<Object[]> l = q.getResultList();
			if (l.size() == 0) {
				existeProjetos = false;
			} else {
				
				for (int x = 0; x < l.size(); x++) {
					tabela = new ProjetosModel();

					if(l.get(x)[0] != null) tabela.setId(((BigDecimal)l.get(x)[0]).intValue());
					else tabela.setId(0);
					
					if(l.get(x)[1] != null) tabela.setNumAneel(((String)l.get(x)[1]));
					else tabela.setNumAneel(null);

					if(l.get(x)[2]!=null) tabela.setNome((String)l.get(x)[2]);
					else tabela.setNome(null);
					
					if(l.get(x)[3]!=null) tabela.setTitulo((String)l.get(x)[3]);
					else tabela.setTitulo(null);

					if(l.get(x)[4] != null) tabela.setInteresse(((BigDecimal)l.get(x)[4]).intValue());
					else tabela.setInteresse(0);

					if(l.get(x)[4] != null) tabela.setStringInteresse(((BigDecimal)l.get(x)[4]).intValue());
					else tabela.setStringInteresse(0);
					
					if(l.get(x)[5]!=null) tabela.setObservacao((String)l.get(x)[5]);
					else tabela.setObservacao(null);

					projetos.add(tabela);
				}
				l.clear();
				l = null;
				existeProjetos = true;
			}
		} catch (Exception e) {
			status += e.getMessage();
			return null;
		}
		if(status != "") {enove.Util.addMessage(status); }
		return projetos;	
	}

	public boolean mtAlterarInteresseProjeto(ProjetosModel camposModel) {
		boolean acao;
		String sSQL;
		
		Usuario usuario = (Usuario)Component.getInstance("usuario");
		status = "";
		if(interesseAtual == 2) {
		sSQL = "INSERT into prj_projeto_interesse(idprojeto, data_cadastro, interesse, data_alteracao, id_usuario, observacao) " +
                    "Values(" + camposModel.getId() + "," +
                    "sysdate, " +
                    camposModel.getInteresse() + "," +
                    "sysdate, " +
                    usuario.getId() + "," +
                    camposModel.getObservacao()+
                    ")";
		} else {
			sSQL = "UPDATE prj_projeto_interesse SET " +
                    "data_alteracao = sysdate," +
                    " interesse = " + camposModel.getInteresse() + ", " +
                    " id_usuario = " + usuario.getId() + ", " +
                    " observacao = '" + camposModel.getObservacao() +
                    "' WHERE idprojeto = " + camposModel.getId();
			}
		
		try {
			EntityManager em = getEM();
			Query q = em.createNativeQuery(sSQL);
			q.executeUpdate();
			acao = true;
		} catch (Exception e) {
			status += "Erro:" + e.getMessage();
			acao = false;
		}
		if (status != "") {
			enove.Util.addMessage(status);
		}
		return acao;
	}
}
