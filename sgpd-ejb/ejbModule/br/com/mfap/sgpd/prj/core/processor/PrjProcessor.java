package br.com.mfap.sgpd.prj.core.processor;

import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.io.LineNumberReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class PrjProcessor {
	private String dirBase;
	
	public PrjProcessor(String dirBase) {
		this.dirBase = dirBase;
	}
	
	public List<HashMap<String, String>> process(String fileName) throws Exception {
		List<HashMap<String, String>> l = new ArrayList<HashMap<String, String>>();
		
		//LineNumberReader reader = new LineNumberReader(new FileReader(dirBase + "/" + fileName));
		LineNumberReader reader = new LineNumberReader(new InputStreamReader(new FileInputStream(dirBase + "/" + fileName), "ISO-8859-1"));
		String lin;
		
		List<String> estruturaList = null;
		int colunaAtual = 0;
		HashMap<String, String> hmAtual = null;
		StringBuffer valor = null;
		
		boolean estrutura = false;
		boolean dados = false;
		
		while((lin = reader.readLine()) != null) {
			lin = lin.trim();
			
			if(lin.equals("<#ESTRUTURA_TABELA#>")) {
				estrutura = true;
				estruturaList = new ArrayList<String>();
			} else if(lin.equals("<#/ESTRUTURA_TABELA#>")) {
				estrutura = false;
			} else if(lin.equals("<#DADOS_TABELA#>")) {
				dados = true;
			} else if(lin.equals("<#R#>")) {
				hmAtual = new HashMap<String, String>();
				colunaAtual = -1;
			} else if(lin.equals("<#C#>")) {
				colunaAtual++;
				valor = new StringBuffer();
			} else if(lin.equals("<#/C#>")) {
				hmAtual.put(estruturaList.get(colunaAtual), valor.toString());
			} else if(lin.equals("<#/R#>")) {
				l.add(hmAtual);
			} else if(lin.equals("<#/DADOS_TABELA#>")) {
				dados = false;
			} else {
				if(estrutura) {
					estruturaList.add(lin);
				} 
				
				if(dados) {
					if(valor.length() > 0)
						valor.append('\n');
					valor.append(lin);
				}
			}
		}
		
		reader.close();
		return l;
	}
}
