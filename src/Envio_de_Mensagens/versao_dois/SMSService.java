package Envio_de_Mensagens.versao_dois;

public class SMSService implements MensagemService{

	@Override
	public String enviar(String mensagem, String destinatario) {
		return "[SMS] Enviado para " + destinatario + ": " + mensagem;
	}
}
