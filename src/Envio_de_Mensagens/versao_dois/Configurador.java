package Envio_de_Mensagens.versao_dois;

public class Configurador {

	public static void main(String[] args) {
		
		MensagemService email = new EmailService();
		
		Aplicacao app1 = new Aplicacao(email);
		System.out.println(app1.processarMensagens("Olá Mundo!", "joao@exemplo.com"));
		
		
		MensagemService sms = new SMSService();
		Aplicacao app2 = new Aplicacao(sms);
		System.out.println(app2.processarMensagens("Aviso Urgente", "912345678"));
		
	}

}
