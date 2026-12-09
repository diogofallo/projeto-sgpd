package br.com.mfap.sgpd.prj.core.extract;

import java.io.File;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Random;

import zip.Zip;

public class PrjExtractor {
	private byte[] data;
	
	public PrjExtractor(byte[] data) {
		this.data = data;
	}
	
	public File extract() throws Exception {
		String dir = "TMP_PRJ_" + new SimpleDateFormat("ddMMyyyyHHmmss").format(new Date());
		
		File f = new File(System.getProperty("java.io.tmpdir") + "/" + dir);
		f.mkdirs();
		
		File filePrj = new File(f.getAbsolutePath() + "/" + new Random().nextInt() + "_" + new SimpleDateFormat("ddMMyyyyHHmmss").format(new Date()) + ".prj");
		FileOutputStream out = new FileOutputStream(filePrj);
		out.write(data);
		out.flush();
		out.close();
		
		Zip zipPrj = new Zip();
		zipPrj.setArchiveFile(filePrj.getAbsolutePath());
		zipPrj.setExtractToPath(f.getAbsolutePath());
		zipPrj.setPassword("@NN3L");
		zipPrj.extractAll();
		
		filePrj.delete();
		return f;
	}
	
	public void extract(String prjFile, String extractFile, String dir) throws Exception {
		Zip zipPrj = new Zip();
		zipPrj.setArchiveFile(prjFile);
		zipPrj.setExtractToPath(dir);
		zipPrj.setPassword("@NN3L");
		if(extractFile == null) {
			zipPrj.extractAll();
		} else {
			zipPrj.extract(extractFile);
		}
	}
	
	public static void main(String[] args) {
		try {
			new PrjExtractor(null).extract("C:/Users/Rodrigo/Documents/MFAP/PRJ/zz.prj", null, "C:/Users/Rodrigo/Documents/MFAP/PRJ/zz");
			System.out.println("Extract OK");
			
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
}
