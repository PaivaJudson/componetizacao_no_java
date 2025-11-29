package Envio_de_Mensagens.versao_tres;

import Envio_de_Mensagens.versao_dois.EmailService;
import Envio_de_Mensagens.versao_dois.MensagemService;
import Envio_de_Mensagens.versao_dois.SMSService;

public class Teste {

	public static void main(String[] args) {
		
		MensagemService email = new EmailService();
		MensagemService sms = new SMSService();
		
		AplicacaoSetter app1 = new AplicacaoSetter();
		AplicacaoSetter app2 = new AplicacaoSetter();
		
		app1.setMensagemService(email);
		app2.setMensagemService(sms);
		
		System.out.println(app1.processarMensagens("Olá Mundo!", "joao@exemplo.com"));
		System.out.println(app2.processarMensagens("Aviso Urgente", "912345678"));
		

	}

}
