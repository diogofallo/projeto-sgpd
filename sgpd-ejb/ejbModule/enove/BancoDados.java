package enove;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

import org.w3c.dom.Document;
import javax.naming.InitialContext;
import javax.naming.Context;

public class BancoDados {
  private String _Servidor;
  private String _BancoDados;
  private String _Login;
  private String _Senha;
  private Connection _Conn = null;
  private Statement[] _CM;
  private ResultSet[] _RS;
  private int nTamanho = 7;
  
  public ResultSet Dados(int Indice) {    
    return(_RS[Indice]);
  }
  
  public BancoDados() {
	  try{
	  //String s = enove.Util.getXmlContent("../../sgpd-ds2.xml");
	  //Document d = enove.Util.getXMLDocumentFromString(s);
	  //String serv = d.getDocumentElement().getElementsByTagName("server").item(0).getTextContent();
	  //String xema = d.getDocumentElement().getElementsByTagName("xema").item(0).getTextContent();
	  //String login = d.getDocumentElement().getElementsByTagName("login").item(0).getTextContent();
	  //String pass = d.getDocumentElement().getElementsByTagName("pass").item(0).getTextContent();
	  this._Servidor = "192.168.10.1";
	  this._BancoDados = "xe";
	  this._Login = "sgpd";
	  this._Senha = "sgpd";
	  
	  FechaConexao();
	  } catch (Exception e){
		  FechaConexao();
		  e.printStackTrace();
	  }
  }
  public String getServidor() {
    return(_Servidor);
  }
  public void setServidor(String Servidor) {
    _Servidor = Servidor;
  }
  public String getBancoDados() {
    return(_BancoDados);
  }
  public Connection getConexao() {
    return(_Conn);
  }
  public void setBancoDados(String BancoDados) {
    _BancoDados = BancoDados;
  }
  public String getLogin() {
    return(_Login);
  }
  public void setLogin(String Login) {
    _Login = Login;
  }
  public String getSenha() {
    return(_Senha);
  }
  public void setSenha(String Senha) {
    _Senha = Senha;
  }
  public boolean FechaConexao() {
    try {
      if (_RS != null) {
        for (int Indice=0;Indice<nTamanho;Indice++) {
          if (_RS[Indice] != null) {
            _RS[Indice].close();
            _RS[Indice] = null;
          }
        }
      } else _RS = new ResultSet[nTamanho];
      if (_CM != null) {
        for (int Indice=0;Indice<nTamanho;Indice++) {
          if (_CM[Indice] != null) {
            _CM[Indice].close();
            _CM[Indice] = null;
          }
        }
      } else _CM = new Statement[nTamanho];
      if (_Conn != null) {
        _Conn.close();
        _Conn = null;
      }
      return(true);
    } catch( Exception er ) {
      return(false);      
    }
  }
  public boolean AbreConexao(String Servidor, String BancoDados, String Login, String Senha) {
    try {
      setServidor(Servidor);
      setBancoDados(BancoDados);
      setLogin(Login);
      setSenha(Senha);
      return(AbreConexao());
    } catch( Exception er ) {
      FechaConexao();  
      return(false);      
    }
  }
  public boolean AbreConexao() {
    try {
      FechaConexao();
      DriverManager.registerDriver (new oracle.jdbc.driver.OracleDriver());
      // Define connection string and make a connection to database
      _Conn = DriverManager.getConnection(
        "jdbc:oracle:thin:@(DESCRIPTION=" +
        "  (ADDRESS_LIST=" +
        "    (ADDRESS=(PROTOCOL=TCP)" +
        "      (HOST=" + getServidor() + ")" +
        "      (PORT=1521)" +
        "    )" +
        "  )" +
        "  (CONNECT_DATA=" +
        "    (SERVER=DEDICATED)" +
        "    (SERVICE_NAME=" + getBancoDados() + ")" +
        "  )" +
        ")", 
        getLogin(), 
        getSenha());
      /*_Conn = DriverManager.getConnection(
        "jdbc:oracle:thin:@"+
        getServidor()+":1521:"+
        getBancoDados(), 
        getLogin(), 
        getSenha());*/
      return(true);
    } catch( Exception er ) {
      FechaConexao();  
      return(false);      
    }
  }
  public boolean AbreConsulta(int Indice, String Consulta) {
    try {
      if (_Conn==null) AbreConexao();      
      if (_Conn==null) {
        return(false);
      }
      if (_RS[Indice] != null) {
        _RS[Indice].close();
        _RS[Indice] = null;
      }
      if (_CM[Indice] != null) {
        _CM[Indice].close();
        _CM[Indice] = null;
      }
      _CM[Indice] = _Conn.createStatement(
              ResultSet.TYPE_SCROLL_SENSITIVE,
            ResultSet.CONCUR_UPDATABLE);      
      _RS[Indice] = _CM[Indice].executeQuery(Consulta);
      return(true);
    } catch( Exception er ) {
      _RS[Indice] = null;
      FechaConsulta(0);  
      return(false);  
    }
  }
  public boolean ExecComando(String Comando) {
    Statement Com = null;
    try {
      if (_Conn==null) AbreConexao();
      if (_Conn==null) {
        return(false);
      }
      Com = _Conn.createStatement();      
      Com.execute(Comando);
      Com.close();
      return(true);
    } catch( Exception er ) {
      if (Com != null) 
        try {Com.close();} catch (Exception e) {}
      return(false);  
    }
  }
  public boolean FechaConsulta(int Indice) {
    if ((Indice>=nTamanho) || (Indice<0))
      return(false);
    else {
      try {
        if (_RS[Indice] != null) {
          _RS[Indice].close();
          _RS[Indice] = null;
        }
      } catch( Exception er ) {
        return(false);      
      }
      try {
        if (_CM[Indice] != null) {
          _CM[Indice].close();
          _CM[Indice] = null;
        }
      } catch( Exception er ) {
        return(false);
      }
      return(true);
    }
  }
}
