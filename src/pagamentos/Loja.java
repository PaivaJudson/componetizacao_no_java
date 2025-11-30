package pagamentos;

import pagamentos.co.ao.MetodoPagamento;

public class Loja {

	
	public void realizarVenda(double valor, MetodoPagamento metodoPagamento) {
		System.out.println("=== Iniciando Venda na Loja ===");
		metodoPagamento.pagar(valor);
		System.out.println("=== Venda Finalizada ===");
	}

}
