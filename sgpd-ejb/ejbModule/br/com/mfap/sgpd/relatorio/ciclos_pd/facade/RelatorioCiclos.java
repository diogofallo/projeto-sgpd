package br.com.mfap.sgpd.relatorio.ciclos_pd.facade;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import org.jboss.seam.Component;

import br.com.mfap.sgpd.relatorio.ciclos_pd.model.RelatorioCiclosDados;
import br.com.mfap.sgpd.relatorio.ciclos_pd.model.RelatorioCiclosBuscas;
import br.com.mfap.sgpd.relatorio.entidade.model.RelatorioEntidadeDados;


public class RelatorioCiclos {
	// Estrutura interna dos dados do relatorio
	private String where = null;
	
	// Parametros
	private int ciclo;
	private List<RelatorioCiclosDados> dados;
	
	
	public int getCiclo() {
		return ciclo;
	}

	public void setCiclo(int ciclo) {
		this.ciclo = ciclo;
	}


	protected EntityManager getEM() {
		return (EntityManager) Component.getInstance("em");
	}
	
	public void PreparaDadosFisico() {
		where = "";
		if (ciclo > 0) {
			where = where + " and a.id = " + String.valueOf(ciclo);
		}
	}
	
	public List<RelatorioCiclosDados> getDados(String s){
		EntityManager em = getEM();		
		Query q = em.createNativeQuery(s);
		List<Object[]> l = q.getResultList();
		List<RelatorioCiclosDados> l2 = new ArrayList<RelatorioCiclosDados>();
		for (int x = 0; x < l.size(); x++) {
			RelatorioCiclosDados f = new RelatorioCiclosDados();
			//Geral
			if (l.get(x)[0] != null) f.setIniapurol((Date)l.get(x)[0]); else f.setIniapurol(null);
			if (l.get(x)[1] != null) f.setFimapurol((Date)l.get(x)[1]); else f.setFimapurol(null);
			if (l.get(x)[2] != null) f.setInioficial((Date)l.get(x)[2]); else f.setInioficial(null);
			if (l.get(x)[3] != null) f.setFimoficial((Date)l.get(x)[3]); else f.setFimoficial(null);
			if (l.get(x)[4] != null) f.setPercpd(((BigDecimal)l.get(x)[4]).doubleValue()); else f.setPercpd(0);
			if (l.get(x)[5] != null) f.setPercee(((BigDecimal)l.get(x)[5]).doubleValue()); else f.setPercee(0);
			if (l.get(x)[6] != null) f.setPercfndct(((BigDecimal)l.get(x)[6]).doubleValue()); else f.setPercfndct(0);
			if (l.get(x)[7] != null) f.setPercepe(((BigDecimal)l.get(x)[7]).doubleValue()); else f.setPercepe(0);	
			if (l.get(x)[8] != null) f.setDatabase((String)l.get(x)[8]); else f.setDatabase("");
			if (l.get(x)[9] != null) f.setCiclo((String)l.get(x)[9]); else f.setCiclo("");
			
			//Coordenador
			if (l.get(x)[10] != null) f.setNome((String)l.get(x)[10]); else f.setNome("");
			if (l.get(x)[11] != null) f.setCpf((String)l.get(x)[11]); else f.setCpf("");
			if (l.get(x)[12] != null) f.setNascimento((Date)l.get(x)[12]); else f.setNascimento(null);
			if (l.get(x)[13] != null) f.setDataini((Date)l.get(x)[13]); else f.setDataini(null);
			if (l.get(x)[14] != null) f.setDatafim((Date)l.get(x)[14]); else f.setDatafim(null);
			
			//Processo
			if (l.get(x)[15] != null) f.setDatasub1((Date)l.get(x)[15]); else f.setDatasub1(null);
			if (l.get(x)[16] != null) f.setProtsub1((String)l.get(x)[16]); else f.setProtsub1("");
			if (l.get(x)[17] != null) f.setDatasub2((Date)l.get(x)[17]); else f.setDatasub2(null);
			if (l.get(x)[18] != null) f.setProtsub2((String)l.get(x)[18]); else f.setProtsub2("");
			if (l.get(x)[19] != null) f.setDatadesp((Date)l.get(x)[19]); else f.setDatadesp(null);
			if (l.get(x)[20] != null) f.setDespnumero((String)l.get(x)[20]); else f.setDespnumero("");
			
			//Propostas-Projetos
			if (l.get(x)[21] != null) f.setProprecint(((BigDecimal)l.get(x)[21]).intValue()); else f.setProprecint(0);
			if (l.get(x)[22] != null) f.setProprecext(((BigDecimal)l.get(x)[22]).intValue()); else f.setProprecext(0);
			if (l.get(x)[23] != null) f.setPropaproint(((BigDecimal)l.get(x)[23]).intValue()); else f.setPropaproint(0);
			if (l.get(x)[24] != null) f.setPropaproext(((BigDecimal)l.get(x)[24]).intValue()); else f.setPropaproext(0);
			
			//1º Submissão
			if (l.get(x)[25] != null) f.setSub1envnov(((BigDecimal)l.get(x)[25]).intValue()); else f.setSub1envnov(0);
			if (l.get(x)[26] != null) f.setSub1envand(((BigDecimal)l.get(x)[26]).intValue()); else f.setSub1envand(0);
			if (l.get(x)[27] != null) f.setSub1aprnov(((BigDecimal)l.get(x)[27]).intValue()); else f.setSub1aprnov(0);
			if (l.get(x)[28] != null) f.setSub1aprand(((BigDecimal)l.get(x)[28]).intValue()); else f.setSub1aprand(0);
			if (l.get(x)[29] != null) f.setSub1repnov(((BigDecimal)l.get(x)[29]).intValue()); else f.setSub1repnov(0);
			if (l.get(x)[30] != null) f.setSub1repand(((BigDecimal)l.get(x)[30]).intValue()); else f.setSub1repand(0);
			if (l.get(x)[31] != null) f.setSub1revnov(((BigDecimal)l.get(x)[31]).intValue()); else f.setSub1revnov(0);
			if (l.get(x)[32] != null) f.setSub1revand(((BigDecimal)l.get(x)[32]).intValue()); else f.setSub1revand(0);
			
			//2º Submissão
			if (l.get(x)[33] != null) f.setSub2envnov(((BigDecimal)l.get(x)[33]).intValue()); else f.setSub2envnov(0);
			if (l.get(x)[34] != null) f.setSub2envand(((BigDecimal)l.get(x)[34]).intValue()); else f.setSub2envand(0);
			if (l.get(x)[35] != null) f.setSub2aprnov(((BigDecimal)l.get(x)[35]).intValue()); else f.setSub2aprnov(0);
			if (l.get(x)[36] != null) f.setSub2aprand(((BigDecimal)l.get(x)[36]).intValue()); else f.setSub2aprand(0);
			if (l.get(x)[37] != null) f.setSub2repnov(((BigDecimal)l.get(x)[37]).intValue()); else f.setSub2repnov(0);
			if (l.get(x)[38] != null) f.setSub2repand(((BigDecimal)l.get(x)[38]).intValue()); else f.setSub2repand(0);
			
			//Projetos-Execução
			if (l.get(x)[39] != null) f.setExecnov(((BigDecimal)l.get(x)[39]).intValue()); else f.setExecnov(0);
			if (l.get(x)[40] != null) f.setExecand(((BigDecimal)l.get(x)[40]).intValue()); else f.setExecand(0);
			
			l2.add(f);			  
		}
		l.clear();
		l = null;
		return l2;
	}
	
	
	public boolean Relatorio() {
		RelatorioCiclosBuscas rfb = new RelatorioCiclosBuscas();
		rfb.setCiclo(where);
		//List<RelatorioCiclosDados> dados;
		try {
			dados = getDados(rfb.getCiclo());
			return true;
		}catch(Exception e){
			dados = null;
			return false;
		}		
	}
	
	public List<RelatorioCiclosDados> getDados() {
		return dados;
	}
	
}
