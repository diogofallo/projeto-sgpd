package br.com.mfap.sgpd.prj.core.upload.action;

import javax.ejb.Local;

@Local
public interface PrjUpload {
	byte[] getData();
	void setData(byte[] data);
	
	String getNome();
	void setNome(String nome);
	
	String upload() throws Exception;
}
