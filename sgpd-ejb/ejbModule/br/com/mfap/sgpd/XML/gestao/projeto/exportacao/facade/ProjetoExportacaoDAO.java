package br.com.mfap.sgpd.XML.gestao.projeto.exportacao.facade;

import java.math.BigDecimal;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import org.jboss.seam.Component;

import br.com.mfap.sgpd.XML.gestao.projeto.exportacao.model.*;

public class ProjetoExportacaoDAO {
	private DadosProjeto projeto;

	public DadosProjeto getProjeto(int idProjeto) {
		EntityManager em = getEM();	
		String SQL="select nvl(a.id,0),nvl(a.duracao,0),nvl(b.cpf,' ')     " + 
		           "from   gestao_projeto_base a, prj_pessoa b             " +
		           "where  b.id=a.id_prj_participante                      " +
		           "and    a.id =                                          " +
		           String.valueOf(idProjeto);
		Query q=em.createNativeQuery(SQL);
		q.setMaxResults(1);
		List<Object[]> o=q.getResultList();
		DadosProjeto dados=new DadosProjeto();
		dados.setNId(((BigDecimal)o.get(0)[0]).intValue());
		dados.setNDuracao(((BigDecimal)o.get(0)[1]).intValue());
		dados.setSCpfGerente(o.get(0)[2].toString());
		SQL="select  b.ID as Chave, substr('0000'||NVL(b.NUMERO_ANEEL, 'NDEF'),-4) as CodEmpresa,  " +
            "        cast(case when NVL(a.ID_FUNCAO_ENTIDADE,6) = 6                                " +
            "        then 'P' end as VARCHAR2(1)) as proponente,                                   " +
            "        cast(case when NVL(a.ID_FUNCAO_ENTIDADE,6) = 1                                " +
            "        then 'E' end as VARCHAR2(1)) as executora,                                    " +
            "        cast(case when NVL(a.ID_FUNCAO_ENTIDADE,6) = 2                                " +
            "        then 'C' end as VARCHAR2(1)) as cooperada                                     " + 
            "from    gestao_projeto_entidade a,                                                    " +
            "        prj_entidade b                                                                " +
            "where   a.id_prj_entidade = b.id and                                                  " +
            "        NVL(a.ID_FUNCAO_ENTIDADE,6) in (2,6,1) and                                      " +
            "        a.id_projeto_base=                                                            " +
            String.valueOf(idProjeto);
		q = em.createNativeQuery(SQL);
		o = q.getResultList();
		DadosEquipeEmpresas emp;
		List<Object[]> o2;
		DadosEquipe eq;
		DadosRecursos rc;
		for(int x = 0; x < o.size(); x++) {
			emp = new DadosEquipeEmpresas();
			emp.setSCodEmpresa(o.get(x)[1].toString());
			if(o.get(x)[2]!=null){
				if(o.get(x)[2].toString().equals("6")){
					if(o.get(x)[1]!=null){
					dados.setSCodEmpresa(o.get(x)[1].toString());
					
				}
					else{dados.setSCodEmpresa("0000");
				}
				}
				emp.setSCodEmpresa(o.get(x)[1].toString());
				emp.setSTipoEmpresa(o.get(x)[2].toString());
				dados.setSCodEmpresa(o.get(x)[1].toString());
			}
			if(o.get(x)[3]!=null)emp.setSTipoEmpresa(o.get(x)[3].toString());
			if(o.get(x)[4]!=null)emp.setSTipoEmpresa(o.get(x)[4].toString());
			SQL=" select        a.nome, nvl(a.cpf,' ')                                    " +
                " from          prj_pessoa a                                     " +
                " where         id in  (select b.id_prj_participante             " +
                " from          gestao_projeto_participante b                    " +
                " where         b.id_prj_entidade='"+o.get(x)[0].toString()+"')  ";
			q = em.createNativeQuery(SQL);
			o2 = q.getResultList();
			for(int y = 0; y < o2.size(); y++) {
				eq = new DadosEquipe();
				eq.setSNomeMb(o2.get(y)[0].toString());
				eq.setSCpfMb(o2.get(y)[1].toString());
				emp.getLEquipe().add(eq);
			}
			SQL=" select     b.codigo, a.valor        "+
			    " from       gestao_custo_entidade a, gestao_classe_contabil b    "+
			    " where      b.id= a.idclassecontabil and a.id_gestao_projeto=    "+
			    String.valueOf(idProjeto)+" and a.identidade = '"+ o.get(x)[0].toString() +"'";
			q = em.createNativeQuery(SQL);
			o2 = q.getResultList();
			for(int h=0;h<o2.size();h++){
				rc=new DadosRecursos();
				rc.setSCodContabil(o2.get(h)[0].toString());
				rc.setNCusto(((BigDecimal)o2.get(h)[1]).doubleValue());
				emp.getLCusto().add(rc);
			}
				dados.getLEquipeEmpresas().add(emp);
		}
		DadosAtividade atividades;
		SQL=" select         b.codigo, nvl(a.descricao, ' ') as descricao, a.custo      " +
            " from           gestao_projeto_atividades a, gestao_atividade b            " +
            " where          b.id = a.id_gestao_atividade and a.id_gestao_projeto =     " +
              idProjeto                                                                   +
            "  order by a.id_gestao_atividade                                           "; 
		q = em.createNativeQuery(SQL);
		o2 = q.getResultList();
		for(int i=0;i<o2.size();i++){
			atividades=new DadosAtividade();
			atividades.setSCodAtividade(o2.get(i)[0].toString());
			atividades.setSDescricaoAtividade(o2.get(i)[1].toString());
			atividades.setNValor(((BigDecimal)o2.get(i)[2]).doubleValue());
			dados.getLAtividades().add(atividades);
		}
		return dados;
	}

	public void setProjeto(DadosProjeto projeto) {
		this.projeto = projeto;
	}
	
	public ProjetoExportacaoDAO() {
		
	}
	
	protected EntityManager getEM() {
		return (EntityManager) Component.getInstance("em");
	}
}
