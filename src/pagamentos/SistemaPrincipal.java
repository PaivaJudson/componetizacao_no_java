package pagamentos;

import pagamentos.co.ao.MetodoPagamento;
import pagamentos.co.ao.PagamentoCartao;
import pagamentos.co.ao.PagamentoPix;

public class SistemaPrincipal {



	public static void main(String[] args) {
		
		MetodoPagamento componentePix = new PagamentoPix();
		MetodoPagamento componenteCartao = new PagamentoCartao();
		
		LojaVirtual lojaHudson = new LojaVirtual(componenteCartao);
		lojaHudson.realizarVenda(250);
		
		System.out.println("Sistema novo de Pagamento");
		Loja lojaGabriel = new Loja();
		lojaGabriel.realizarVenda(20, componenteCartao);
		lojaGabriel.realizarVenda(30, componentePix);;
		

	}

}
