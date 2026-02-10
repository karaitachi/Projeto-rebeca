package service;

import model.*;
import java.util.ArrayList;
import java.util.List;

public class MesaService {
    public static List<Mesa> mesas = new ArrayList<>();

    static {
        for (int i = 1; i <= 10; i++) {
            mesas.add(new Mesa(i));
        }
    }

    public static void listarTodas() {
        mesas.forEach(m ->
            System.out.println("Mesa " + m.getNumero() + " [" + m.getStatus() + "]")
        );
    }

    public static void listarPorStatus(StatusMesa status) {
        mesas.stream()
             .filter(m -> m.getStatus() == status)
             .forEach(m ->
                System.out.println("Mesa " + m.getNumero())
             );
    }

    public static Mesa buscar(int numero) {
        return mesas.stream()
                .filter(m -> m.getNumero() == numero)
                .findFirst()
                .orElse(null);
    }
}
