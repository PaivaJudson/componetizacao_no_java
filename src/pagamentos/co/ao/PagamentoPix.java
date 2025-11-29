package pagamentos.co.ao;

public class PagamentoPix implements MetodoPagamento{

	public PagamentoPix() {}

	@Override
	public String pagar(double valor) {
		return "Gerando QR Code PIX no valor de "+valor;
	}

}
