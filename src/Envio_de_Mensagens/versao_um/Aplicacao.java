package Envio_de_Mensagens.versao_um;

public class Aplicacao {
	
	private EmailService servico = new EmailService();
	
	public void processarMensagens(String msg, String rec) {
		servico.enviar(msg, rec);
	}
	
}
