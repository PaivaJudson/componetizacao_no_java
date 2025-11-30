package pagamentos.co.ao;

public class PagamentoCartao implements MetodoPagamento{
	
	public PagamentoCartao() {}

	@Override
	public String pagar(double valor) {
		return "Processando "+ valor + " no credito";
	}

}
