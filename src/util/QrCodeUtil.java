package util;

public class QrCodeUtil {

    
    public static void gerarQrCode(String texto) {
        System.out.println("\n=== QR CODE PIX ===\n");

        int size = 21;

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
               
                if ((i * j + texto.hashCode()) % 2 == 0) {
                    System.out.print("██");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }

        System.out.println("\nPIX COPIA E COLA:");
        System.out.println(texto);
    }
}
