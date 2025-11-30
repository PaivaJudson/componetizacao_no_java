package Envio_de_Mensagens.versao_tres;

import Envio_de_Mensagens.versao_dois.MensagemService;

public class AplicacaoSetter {
	
	private MensagemService servico;
	
	
	public void setMensagemService(MensagemService servico) {
		this.servico = servico; 
	}
	
	public String processarMensagens(String msg, String rec) {
		if (servico != null) {
			return servico.enviar(msg, rec);
		}
		return "Erro: Serviço de mensagem não foi injetado!";
	}

}
