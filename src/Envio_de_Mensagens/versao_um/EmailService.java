package Envio_de_Mensagens.versao_um;

public class EmailService {
	public String enviar(String mensagem, String destinatario) {
		return "Email enviado para " + destinatario + ": " + mensagem;
	}
}
