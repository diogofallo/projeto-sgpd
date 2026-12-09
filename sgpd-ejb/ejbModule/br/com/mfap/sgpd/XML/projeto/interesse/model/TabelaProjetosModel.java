/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package br.com.mfap.sgpd.XML.projeto.interesse.model;

/**
 *
 * @author pedropaulo
 */
public class TabelaProjetosModel {

    private int idprojetos;
    private String descricao;
    private String nome;
    private int interesse;

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public int getIdprojetos() {
        return idprojetos;
    }

    public void setIdprojetos(int idprojetos) {
        this.idprojetos = idprojetos;
    }

    public int getInteresse() {
        return interesse;
    }

    public void setInteresse(int interesse) {
        this.interesse = interesse;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
    

}
