package enove;

import java.text.DecimalFormat;
import javax.xml.XMLConstants;  
import javax.xml.parsers.DocumentBuilder;  
import javax.xml.parsers.DocumentBuilderFactory;  
import javax.xml.validation.Schema;  
import javax.xml.validation.SchemaFactory;  
import javax.xml.validation.Validator;  
import javax.xml.parsers.ParserConfigurationException;  
import java.io.*;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;
import javax.xml.transform.*;
import javax.xml.transform.dom.*;
import javax.xml.transform.stream.*;
import org.w3c.dom.Document;  
import org.xml.sax.SAXException;  
import java.nio.charset.Charset;

import br.com.mfap.sgpd.usuario.model.Usuario;

public class Util {
  /*public static String HTMLEntityEncode( String s ) {
    StringBuffer buf = new StringBuffer();
    int len = (s == null ? -1 : s.length());
    for ( int i = 0; i < len; i++ ) {
      char c = s.charAt( i );
      if ( c>='a' && c<='z' || c>='A' && c<='Z' || c>='0' && c<='9' ) {
        buf.append( c );
      } else  {
        buf.append( "&#" + (int)c + ";" );
      }
    }
    return buf.toString();
  }*/
  private static String usuarioAtivo;
  private static int id_MenuAtivo;	
  
  public static Charset ISO8859() {
	  return Charset.forName("ISO-8859-1");
  }

  public static String RightStr (String Entrada, int Tamanho) { //Criado por Paulo em 19/03/2009
      if ((Tamanho > Entrada.length()) || (Tamanho < 0))
    	  return "";
      else
    	  return Entrada.substring(Entrada.length()-Tamanho);
  }

  public static String LeftStr (String Entrada, int Tamanho) { //Alterado por Paulo em 19/03/2009
      if ((Tamanho > Entrada.length()) || (Tamanho < 0))
    	  return "";
      else
    	  return Entrada.substring(0, Tamanho);
  }
  public static final String escapeHTML(String s){
   StringBuffer sb = new StringBuffer();
   int n = s.length();
   for (int i = 0; i < n; i++) {
      char c = s.charAt(i);
      switch (c) {
         case '<': sb.append("&lt;"); break;
         case '>': sb.append("&gt;"); break;
         case '&': sb.append("&amp;"); break;
         case '"': sb.append("&quot;"); break;
         case 'à': sb.append("&agrave;");break;
         case 'À': sb.append("&Agrave;");break;
         case 'â': sb.append("&acirc;");break;
         case 'Â': sb.append("&Acirc;");break;
         case 'ä': sb.append("&auml;");break;
         case 'Ä': sb.append("&Auml;");break;
         case 'å': sb.append("&aring;");break;
         case 'Å': sb.append("&Aring;");break;
         case 'æ': sb.append("&aelig;");break;
         case 'Æ': sb.append("&AElig;");break;
         case 'ç': sb.append("&ccedil;");break;
         case 'Ç': sb.append("&Ccedil;");break;
         case 'é': sb.append("&eacute;");break;
         case 'É': sb.append("&Eacute;");break;
         case 'è': sb.append("&egrave;");break;
         case 'È': sb.append("&Egrave;");break;
         case 'ê': sb.append("&ecirc;");break;
         case 'Ê': sb.append("&Ecirc;");break;
         case 'ë': sb.append("&euml;");break;
         case 'Ë': sb.append("&Euml;");break;
         case 'ï': sb.append("&iuml;");break;
         case 'Ï': sb.append("&Iuml;");break;
         case 'ô': sb.append("&ocirc;");break;
         case 'Ô': sb.append("&Ocirc;");break;
         case 'ö': sb.append("&ouml;");break;
         case 'Ö': sb.append("&Ouml;");break;
         case 'ó': sb.append("&oacute;");break;
         case 'Ó': sb.append("&Oacute;");break;
         case 'ø': sb.append("&oslash;");break;
         case 'Ø': sb.append("&Oslash;");break;
         case 'ß': sb.append("&szlig;");break;
         case 'ù': sb.append("&ugrave;");break;
         case 'Ù': sb.append("&Ugrave;");break;         
         case 'û': sb.append("&ucirc;");break;         
         case 'Û': sb.append("&Ucirc;");break;
         case 'ü': sb.append("&uuml;");break;
         case 'Ü': sb.append("&Uuml;");break;
         case '®': sb.append("&reg;");break;         
         case '©': sb.append("&copy;");break;   
         case '€': sb.append("&euro;"); break;
         // be carefull with this one (non-breaking whitee space)
         //case ' ': sb.append("&nbsp;");break;         
         
         default:  sb.append(c); break;
      }
   }
   return sb.toString();
}
  
  public static final String EscapeUTF8(String s){
   StringBuffer sb = new StringBuffer();
   //s = "aêb";
   String testa = "àÀâÂäÄåÅæÆçÇéÉèÈêÊëËïÏôÔöÖóÓøØßùÙûÛüÜ®©€";
   int n = s.length();
   try {
   for (int i = 0; i < n; i++) {
      if (testa.contains(s.subSequence(i, i + 1))) {
          sb.append(new String(s.substring(i, i + 1).getBytes("UTF8"), "UTF8"));
      } else {
          sb.append(s.substring(i, i + 1));
      }
   }
   } catch (Exception e){
       return e.getMessage(); //null;
   }
   return sb.toString();
}
  
  
  public static String stringToHTMLString(String string) {
    StringBuffer sb = new StringBuffer(string.length());
    // true if last char was blank
    boolean lastWasBlankChar = false;
    int len = string.length();
    char c;

    for (int i = 0; i < len; i++)
        {
        c = string.charAt(i);
        if (c == ' ') {
            // blank gets extra work,
            // this solves the problem you get if you replace all
            // blanks with &nbsp;, if you do that you loss 
            // word breaking
            if (lastWasBlankChar) {
                lastWasBlankChar = false;
                sb.append("&nbsp;");
                }
            else {
                lastWasBlankChar = true;
                sb.append(' ');
                }
            }
        else {
            lastWasBlankChar = false;
            //
            // HTML Special Chars
            if (c == '"')
                sb.append("&quot;");
            else if (c == '&')
                sb.append("&amp;");
            else if (c == '<')
                sb.append("&lt;");
            else if (c == '>')
                sb.append("&gt;");
            else if (c == '\n')
                // Handle Newline
                sb.append("&lt;br/&gt;");
            else {
                int ci = 0xffff & c;
                if (ci < 160 )
                    // nothing special only 7 Bit
                    sb.append(c);
                else {
                    // Not 7 Bit use the unicode system
                    sb.append("&#");
                    sb.append(new Integer(ci).toString());
                    sb.append(';');
                    }
                }
            }
        }
    return sb.toString();
}  
  public static String QuotedStr(String str) {
    return("'" + str.replaceAll("'", "''") + "'");
  } 
  /**
  * Produce a String of a given repeating character.
  * The .intern is in case you are producing the same strings over and over.
  * @param c
  * the character to repeat
  * @param count
  * the number of times to repeat
  * @return String, e.g. StrRepeat('*',4) returns "****"
  */
  public final static String StrRepeat ( char c, int count ) {
    char[] s = new char[ count ];
    for ( int i = 0; i < count; i++ ) {
      s[ i ] = c;
    }
    return new String( s ).intern();
 } // end StrRepeat
  public static String DoubleToStrPonto(double valor, int Casas) {
    try {
      DecimalFormat myFormatter = new DecimalFormat("0." + StrRepeat('0',Casas));
      return myFormatter.format(valor).replace(',', '.');
    } catch(Exception e) {
      return e.getLocalizedMessage();
    }
  }
  public static String DoubleToStrPonto(double valor) {
    try {
      DecimalFormat myFormatter = new DecimalFormat("0.00");
      return myFormatter.format(valor).replace(',', '.');
    } catch(Exception e) {
      return e.getLocalizedMessage();
    }
  }
  /**
  ** pad a string S with a size of N with char C 
  ** on the left (True) or on the right(flase)
  **/
  public static String padString ( String s, int n, char c , boolean paddingLeft  ) {
    if (s == null) s="";
    StringBuffer str = new StringBuffer(s);
    int strLength  = str.length();
    if ( n > 0 && n > strLength ) {
      for ( int i = 0; i <= n ; i ++ ) {
            if ( paddingLeft ) {
              if ( i < n - strLength ) str.insert( 0, c );
            }
            else {
              if ( i > strLength ) str.append( c );
            }
      }
    }
    return str.toString();
  }
  public static String getStringFromDocument(Document doc) {
	    try {
	    	DOMSource source = new DOMSource(doc); 
	      StringWriter resultado = new StringWriter();
	      Result result2 = new StreamResult(resultado);
	      Transformer xformer = TransformerFactory.newInstance().newTransformer();
	      xformer.setOutputProperty(OutputKeys.ENCODING, ISO8859().name()); //Erro da aneel
	      xformer.transform(source, result2);
	      String sResultado = resultado.toString();
	      return(sResultado);
	    } catch(Exception ex) {
	      return "ERRO:" + ex.getMessage();
	    }
  }    
  public static boolean writeStringToFile(String filename, String Texto) {
    FileWriter fw = null;
    try {
      File file = new File(filename);
      fw = new FileWriter(file);
      fw.write(Texto);
      fw.flush();
      fw.close();
      return(true);
    } catch (IOException e) {
      if (fw != null) 
        try { fw.close(); } catch (Exception e2) {}
      return(false);
    }      
  }
  public static boolean writeXmlToFile(String filename, Document document) {
    try {
      Source source = new DOMSource(document); 
      File file = new File(filename);
      Result result = new StreamResult(file);
      Transformer xformer = TransformerFactory.newInstance().newTransformer();
      xformer.transform(source, result);
      return(true);
    } catch (TransformerConfigurationException e) {
      return(false);
      //System.out.println("TransformerConfigurationException: " + e);
    } catch (TransformerException e) {
      return(false);
      //System.out.println("TransformerException: " + e);
    }
  }
  public static Document getXMLDocumentFromDocument(Document Documento) {
    try {  
      DocumentBuilderFactory bf = DocumentBuilderFactory.newInstance();
      bf.setValidating(true);
      bf.setNamespaceAware(true);
      DocumentBuilder builder = bf.newDocumentBuilder();  

      Source source = new DOMSource(Documento); 
      StringWriter resultado = new StringWriter();
      Result result2 = new StreamResult(resultado);
      Transformer xformer = TransformerFactory.newInstance().newTransformer();
      xformer.transform(source, result2);
      ByteArrayInputStream is = new ByteArrayInputStream (resultado.toString().getBytes()); 
      return(builder.parse(is));  
    } catch (ParserConfigurationException e) {  
      return(null);
    } catch (Exception e) {
      return(null);      
    }
  }
  
  public static Document getXMLDocumentFromString(String s) {
    try {  
      DocumentBuilderFactory bf = DocumentBuilderFactory.newInstance();
      bf.setValidating(true);
      bf.setNamespaceAware(true);
      
      DocumentBuilder builder = bf.newDocumentBuilder();  

      ByteArrayInputStream is = new ByteArrayInputStream (s.getBytes("UTF8"));
      
      //OutputStream 
      return(builder.parse(is));  
    } catch (ParserConfigurationException e) {  
        //enove.Erro er = new enove.Erro();
        //er.setMensagem(e.getMessage());
        //er.setCodigo(9999);
        //enove.LogErro.SalvaLogErro(er);
      return(null);
    } catch (Exception e) {
        //enove.Erro er = new enove.Erro();
        //er.setMensagem(e.getMessage());
        //er.setCodigo(9999);
        //enove.LogErro.SalvaLogErro(er);
      return(null);      
    }
  }
  
  
  
  
  public static String getXmlContent(String xmlFile) {  
         String retorno = "";  
         try {  
             BufferedReader reader = new BufferedReader(new FileReader(xmlFile));  
             String aux = null;  
             while ((aux = reader.readLine()) != null) {  
                 retorno += aux;  
             }  
             reader.close();  
         } catch (FileNotFoundException e) {  
             e.printStackTrace();  
         } catch (IOException e) {  
             e.printStackTrace();  
         }  
         return retorno;  
     }  
  public static void GravaRetorno(String xmlFile, String conteudo) {  
         try {  
             FileOutputStream file = new FileOutputStream(xmlFile, false);  
             file.write(conteudo.getBytes());  
             file.close();  
         } catch (FileNotFoundException e) {  
             e.printStackTrace();  
         } catch (IOException e) {  
             e.printStackTrace();  
         }  
     }  
  public static void ValidateXml(String xml, String xsd) {  
         try {  
             // Parse an XML document into a DOM tree.  
             DocumentBuilder parser = DocumentBuilderFactory.newInstance().newDocumentBuilder();  
             Document document = parser.parse(new File(xml));  
   
             // Create a SchemaFactory capable of understanding WXS schemas.  
             SchemaFactory factory = SchemaFactory.newInstance(XMLConstants.XML_NS_URI);  
   
             // Load a WXS schema, represented by a Schema instance.  
             Source schemaFile = new StreamSource(new File(xsd));  
             Schema schema = factory.newSchema(schemaFile);  
   
             // Create a Validator object, which can be used to validate  
             // an instance document.  
             Validator validator = schema.newValidator();  
   
             // Validate the DOM tree.  
             validator.validate(new DOMSource(document));  
   
         } catch (ParserConfigurationException e) {  
             e.printStackTrace();  
         } catch (SAXException e) {  
             e.printStackTrace();  
         } catch (IOException e) {  
             e.printStackTrace();  
         }  
     }  
  public static String readTextFile(String fullPathFilename) throws IOException {
	  StringBuffer fileData = new StringBuffer(1000);
      BufferedReader reader = new BufferedReader(new FileReader(fullPathFilename));
      char[] buf = new char[1024];
      int numRead=0;
      while((numRead=reader.read(buf)) != -1){
                String readData = String.valueOf(buf, 0, numRead);
                fileData.append(readData);
                buf = new char[1024];
      }
      reader.close();
      return fileData.toString();
  }

  public static void addMessage(String msg) {
        FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_ERROR, msg, msg);
        FacesContext fc = FacesContext.getCurrentInstance();
        fc.addMessage(null, facesMsg);
  }

  public static void addMessageInfo(String msg) {
	  Util.addMessageInfo(null, msg);
  }


  public static void addMessageInfo(String id, String msg) {
      FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, msg, msg);
      FacesContext fc = FacesContext.getCurrentInstance();
      fc.addMessage(id, facesMsg);
  }
  public static void setUsuarioAtivo(String usuarioAtivo){
	  Util.usuarioAtivo = usuarioAtivo;
  }
  
  public static String getUsuarioAtivo(){
	  return Util.usuarioAtivo;
  }
  
  public static void setId_MenuAtivo(int id_MenuAtivo){
	  Util.id_MenuAtivo = id_MenuAtivo;
  }
  
  public static int getId_MenuAtivo(){
	  return Util.id_MenuAtivo;
  }
  
}
