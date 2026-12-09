package br.com.mfap.sgpd.web.lov;

public class LovFormaters {
	public String formatCpf(String cpf) {
		if(cpf != null)
			return cpf.replace(".", "").replace("-", "");
		
		return null;
	}
}