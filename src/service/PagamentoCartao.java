package service;

public class PagamentoCartao implements PagamentoService {
    public void pagar(double valor) {
        System.out.println("Pagamento no cartão aprovado: R$ " + valor);
    }
}
