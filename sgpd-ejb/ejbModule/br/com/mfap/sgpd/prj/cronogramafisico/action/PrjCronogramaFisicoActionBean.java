package br.com.mfap.sgpd.prj.cronogramafisico.action;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;

import javax.ejb.Stateless;

import org.jboss.seam.ScopeType;
import org.jboss.seam.annotations.In;
import org.jboss.seam.annotations.Name;

import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjCicloProjeto;
import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjCronogramaFisico;
import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjEtapaProjeto;
import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;
import br.com.mfap.sgpd.util.ComparatorFactory;

@Stateless @Name("prj.cronogromaFisicoAction")
public class PrjCronogramaFisicoActionBean implements PrjCronogramaFisicoAction {
	@In(required=false, scope=ScopeType.SESSION, value="prj.ativo")
	private PrjProjeto projeto;
	
	public List<HashMap> getHmCronogramaList() {
		List<HashMap> l = new ArrayList<HashMap>();
		
		Comparator<HashMap> cHm = new Comparator<HashMap>() {
			public int compare(HashMap h1, HashMap h2) {
				Integer ano = (Integer) h1.get("ano");
				Integer ano2 = (Integer) h2.get("ano");
				
				int cAno =  ano.compareTo(ano2);
				if(cAno == 0) {
					Integer numero = (Integer) h1.get("numero");
					Integer numero2 = (Integer) h2.get("numero");
					
					return numero.compareTo(numero2);
				}
				
				return cAno;
			}
		};
		
		if(projeto != null) {
			for(PrjCicloProjeto ciclo : projeto.getCicloList()) {
				Collections.sort(ciclo.getEtapaList(), ComparatorFactory.prjEtapaProjeto());
				for(int i=0; i<ciclo.getEtapaList().size(); i++) {
					PrjEtapaProjeto etapa = ciclo.getEtapaList().get(i);
					HashMap hm = new HashMap();
					
					hm.put("id", etapa.getId());
					hm.put("numero", i + 1);
					hm.put("nome", etapa.getNome());
					hm.put("ano", ciclo.getNumeroCiclo());
					
					for(PrjCronogramaFisico cronograma : etapa.getCronogramaFisicoList()) {
						if(cronograma.getFlag().equals("PRJ"))
							hm.put("mes_" + cronograma.getMes(), Boolean.TRUE);
					}
					
					l.add(hm);
				}
			}
		}
		
		Collections.sort(l, cHm);
		return l;
	}
}
