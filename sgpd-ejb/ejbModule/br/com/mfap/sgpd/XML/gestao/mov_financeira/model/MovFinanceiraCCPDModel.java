package br.com.mfap.sgpd.XML.gestao.mov_financeira.model;



public class MovFinanceiraCCPDModel {

	private int id;
    private int id_usuario;
	private String cod_empresa;
    private int mesref;
    private int anoref;
    private String obs;
    private double vlr_rol_mesref;
    private double vlr_fndct_mesref;
    private double vlr_mme_mesref;
    private double vlr_aneel_mesref;
    private double sld_mesant_mesref;
    private double lanc_aneel_mesref219;
    private double lanc_aneel_mesref316;
    private double vlr_selic_mesref;
    private double vlr_totped_mesref;
    
    
    
    public MovFinanceiraCCPDModel() {
    }

    public MovFinanceiraCCPDModel(int id_mfccpd,String cod_empresa, int mesref, int anoref,double vlr_rol_mesref,
            double vlr_fndct_mesref, double vlr_mme_mesref, double vlr_aneel_mesref,
            double sld_mesant_mesref, double lanc_aneel_mesref219, double lanc_aneel_mesref316,
            double vlr_selic_mesref, double vlr_totped_mesref, String obs, int id_usuario) {

        this.id = id_mfccpd;
        this.cod_empresa = cod_empresa;
        this.mesref = mesref;
        this.anoref = anoref;
        this.vlr_rol_mesref = vlr_rol_mesref;
        this.vlr_fndct_mesref = vlr_fndct_mesref;
        this.vlr_mme_mesref = vlr_mme_mesref;
        this.vlr_aneel_mesref = vlr_aneel_mesref;
        this.sld_mesant_mesref = sld_mesant_mesref;
        this.lanc_aneel_mesref219 = lanc_aneel_mesref219;
        this.lanc_aneel_mesref316 = lanc_aneel_mesref316;
        this.vlr_selic_mesref = vlr_selic_mesref;
        this.vlr_totped_mesref = vlr_totped_mesref;
        this.obs = obs;
        this.id_usuario = id_usuario;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
    
    public int getId_usuario() {
        return id_usuario;
    }

    public void setId_usuario(int id_usuario) {
        this.id_usuario = id_usuario;
    }
    
    public String getCod_empresa() {
        return cod_empresa;
    }

    public void setCod_empresa(String cod_empresa) {
        this.cod_empresa = cod_empresa;
    }

    public int getMesref() {
        return mesref;
    }

    public void setMesref(int mesref) {
        this.mesref = mesref;
    }

    public String getObs() {
        return obs;
    }

    public void setObs(String obs) {
        this.obs = obs;
    }
    
     public int getAnoref() {
        return anoref;
    }

    public void setAnoref(int anoref) {
        this.anoref = anoref;
    }

    public double getVlr_rol_mesref() {
        return vlr_rol_mesref;
    }

    public void setVlr_rol_mesref(double vlr_rol_mesref) {
        this.vlr_rol_mesref = vlr_rol_mesref;
    }

    public double getVlr_fndct_mesref() {
        return vlr_fndct_mesref;
    }

    public void setVlr_fndct_mesref(double vlr_fndct_mesref) {
        this.vlr_fndct_mesref = vlr_fndct_mesref;
    }

    public double getLanc_aneel_mesref219() {
        return lanc_aneel_mesref219;
    }

    public void setLanc_aneel_mesref219(double lanc_aneel_mesref219) {
        this.lanc_aneel_mesref219 = lanc_aneel_mesref219;
    }

    public double getLanc_aneel_mesref316() {
        return lanc_aneel_mesref316;
    }

    public void setLanc_aneel_mesref316(double lanc_aneel_mesref316) {
        this.lanc_aneel_mesref316 = lanc_aneel_mesref316;
    }

    public double getSld_mesant_mesref() {
        return sld_mesant_mesref;
    }

    public void setSld_mesant_mesref(double sld_mesant_mesref) {
        this.sld_mesant_mesref = sld_mesant_mesref;
    }

    public double getVlr_aneel_mesref() {
        return vlr_aneel_mesref;
    }

    public void setVlr_aneel_mesref(double vlr_aneel_mesref) {
        this.vlr_aneel_mesref = vlr_aneel_mesref;
    }

    public double getVlr_mme_mesref() {
        return vlr_mme_mesref;
    }

    public void setVlr_mme_mesref(double vlr_mme_mesref) {
        this.vlr_mme_mesref = vlr_mme_mesref;
    }

    public double getVlr_selic_mesref() {
        return vlr_selic_mesref;
    }

    public void setVlr_selic_mesref(double vlr_selic_mesref) {
        this.vlr_selic_mesref = vlr_selic_mesref;
    }

    public double getVlr_totped_mesref() {
        return vlr_totped_mesref;
    }

    public void setVlr_totped_mesref(double vlr_totped_mesref) {
        this.vlr_totped_mesref = vlr_totped_mesref;
    }
}
