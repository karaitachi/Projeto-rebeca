package service;

import util.QrCodeUtil;

public class PagamentoPix implements PagamentoService {

    @Override
    public void pagar(double valor) {

        String pixCopiaCola = gerarPix(valor);

        System.out.println("\nPagamento via PIX");
        System.out.println("Valor: R$ " + valor);

        QrCodeUtil.gerarQrCode(pixCopiaCola);

        System.out.println("\nAguardando pagamento...");
        System.out.println("Pagamento confirmado!");
    }

    private String gerarPix(double valor) {
        return "00020126360014BR.GOV.BCB.PIX"
                + "0114+558399999999"
                + "520400005303986"
                + "5405" + String.format("%.2f", valor).replace(".", "")
                + "5802BR"
                + "5909SEU BASTIAO"
                + "6008CAICO-RN"
                + "6304ABCD";
    }
}
