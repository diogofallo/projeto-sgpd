package br.com.mfap.sgpd.noticia.facade;

import java.util.Date;
import java.util.List;

import javax.ejb.Local;

import br.com.mfap.sgpd.noticia.model.Noticia;
import br.com.mfap.sgpd.template.GenericFacade;

@Local
public interface NoticiaFacade extends GenericFacade<Noticia> {
	public List<Noticia> findNoticias(String codigo, String titulo, Date dataInicial, Date dataFinal);
	public List<Noticia> findValidas();
}
