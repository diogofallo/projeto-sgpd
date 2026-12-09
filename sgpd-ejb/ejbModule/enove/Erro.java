/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package enove;

/**
 *
 * @author paulorobfer
 */
public class Erro {
  int _Codigo;
  String _Mensagem;
  int _Status;
  public Erro() {
    _Codigo = 0;
    _Mensagem = "";
    _Status = 0;
  }
  public int getCodigo() {
    return(_Codigo);
  }
  public void setCodigo(int Cod) {
    _Codigo = Cod;
  }
  public String getMensagem() {
    return(_Mensagem);
  }
  public void setMensagem(String Mens) {
    _Mensagem = Mens;
  }
  public int getStatus() {
    return(_Status);
  }
  /**
   * when a.status = 1 then 'A enviar' 
   * when a.status = 2 then 'Enviado com sucesso e aguardando verificação' 
   * when a.status = 3 then 'Enviado e processado com sucesso' 
   * when a.status = 4 then 'Erro de retorno' 
   * when a.status = 5 then 'Erro de envio' 
   * when a.status = 6 then 'Sefaz inoperante' 
   * when a.status = 7 then 'Erro de conexão com a Sefaz'
   * when a.status = 8 then 'Erro interno antes do envio do lote à Sefaz'
   * @param st
   */
  public void setStatus(int st) {
    _Status = st;
  }
}
