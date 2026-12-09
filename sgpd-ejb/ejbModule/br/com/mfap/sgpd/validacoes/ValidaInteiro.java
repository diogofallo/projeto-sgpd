package br.com.mfap.sgpd.validacoes;

import javax.faces.component.UIComponent;
import javax.faces.component.UIInput;
import javax.faces.context.FacesContext;
import javax.faces.validator.Validator;
import javax.faces.validator.ValidatorException;
/**
 *
 * @author diogo
 */
public class ValidaInteiro implements Validator{

    public void validate(FacesContext context, UIComponent toValidate, Object value) throws ValidatorException {
        String mensagem = "";
        String s = (String) value;

        try {
            Integer.parseInt(s);
        } catch (Exception e) {
            ((UIInput)toValidate).setValid(false);
            mensagem = "Erro no campo " + ((UIInput)toValidate).getId() + "(Valor deve ser um número)";
            if(mensagem != "") {enove.Util.addMessage(mensagem); }
        }
    }
}
