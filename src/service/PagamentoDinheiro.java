package service;

public class PagamentoDinheiro implements PagamentoService {
    public void pagar(double valor) {
        System.out.println("Pagamento em dinheiro: R$ " + valor);
    }
}
