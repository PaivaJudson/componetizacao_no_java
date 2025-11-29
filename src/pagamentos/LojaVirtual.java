package pagamentos;

import pagamentos.co.ao.MetodoPagamento;

public class LojaVirtual {

	private final MetodoPagamento metodoPagamento;
	
	public LojaVirtual(MetodoPagamento metodoPagamentoInjetado) {
		this.metodoPagamento = metodoPagamentoInjetado;
	}
	
	public void realizarVenda(double valor) {
		System.out.println("=== Iniciando Venda na Loja ===");
		this.metodoPagamento.pagar(valor);
		System.out.println("=== Venda Finalizada ===");
	}

}
