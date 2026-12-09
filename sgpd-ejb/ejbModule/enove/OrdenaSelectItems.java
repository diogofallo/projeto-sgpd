package enove;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import javax.faces.model.SelectItem;

public class OrdenaSelectItems implements Comparator {
	
	   private static OrdenaSelectItems instance;

	   private synchronized static OrdenaSelectItems getInstance() {
	      if (instance == null) {
	         instance = new OrdenaSelectItems();
	      }
	      return instance;
	   }

	   /**
	    * Construtor privado somente para prevenir tentativas de instância direta
	    * da classe
	    * 
	    */
	   private OrdenaSelectItems() {
	      super();
	   }

	   public int compare(Object primeiro, Object segundo) {
	      try {
	         if (!(primeiro == null || segundo == null)) {
                return ((SelectItem) primeiro).getLabel().compareToIgnoreCase(((SelectItem) segundo).getLabel());
	         }
	      } catch (Exception e) {
	         
	      }
	      return -1;
	   }

	   /**
	    * Método responsável por retorna uma lista de SelectItem ordenada pelo label
	    * 
	    * @param lista
	    * @param campo
	    * @return
	    */

	   public static List ordena(List lista) {
	      if (lista != null && !lista.isEmpty()) {
	         Collections.sort(lista, getInstance());
	      }
	      return lista;
	   }
}
