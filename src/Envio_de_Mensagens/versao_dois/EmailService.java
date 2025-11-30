package Envio_de_Mensagens.versao_dois;

public class EmailService implements MensagemService{

	@Override
	public String enviar(String mensagem, String destinatario) {
		return "[EMAIL] Enviado para " + destinatario + " : " + mensagem;
	}
}
