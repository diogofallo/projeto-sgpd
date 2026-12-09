package br.com.mfap.sgpd.prj.core;

import java.io.File;

import br.com.mfap.sgpd.prj.core.extract.PrjExtractor;
import br.com.mfap.sgpd.prj.core.processor.PrjProxy;
import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;

public class PrjLoader {
	private PrjExtractor extractor;
	
	public PrjLoader(byte[] data) {
		extractor = new PrjExtractor(data);
	}
	
	public void load(PrjProjeto projeto) throws Exception {
		File dir = extractor.extract();
		
		PrjProxy proxy = new PrjProxy(projeto, dir);
		proxy.processList(dir.getAbsolutePath());
		
		
		for(File f : dir.listFiles()) {
			f.delete();
		}
		
		dir.delete();
	}
}
