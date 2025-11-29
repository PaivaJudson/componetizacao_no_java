package Envio_de_Mensagens.versao_dois;

public class Aplicacao {
	
	private MensagemService servico;

	public Aplicacao(MensagemService servico) {
		this.servico = servico;
	}
	
	public String processarMensagens(String msg, String rec) {
		return servico.enviar(msg, rec);
	}
}
