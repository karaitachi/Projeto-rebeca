package controller;

import model.*;
import service.*;
import util.Input;

import java.util.ArrayList;
import java.util.List;

public class SistemaController {

    // ===== LISTA DE GARÇONS =====
    private static final List<Garcom> GARCONS = new ArrayList<>();

    static {
        GARCONS.add(new Garcom("Matheus William", "garcom@bastiao.com", "123"));
        GARCONS.add(new Garcom("João", "joao@bastiao.com", "111"));
        GARCONS.add(new Garcom("Maria", "maria@bastiao.com", "222"));
    }

    private static Garcom garcomLogado;
    private static Comanda comandaAtual;

    // ========= PONTO DE ENTRADA =========
    public static void iniciar() {
        if (!login()) {
            System.out.println("Encerrando sistema.");
            return;
        }

        menuPrincipal();
        System.out.println("Sistema encerrado.");
    }

    // ========= LOGIN  =========
    private static boolean login() {
        System.out.println("=== LOGIN DO GARÇOM ===");

        System.out.print("Email: ");
        String email = Input.sc.nextLine();

        System.out.print("Senha: ");
        String senha = Input.sc.nextLine();

        for (Garcom g : GARCONS) {
            if (g.autenticar(email, senha)) {
                garcomLogado = g;
                System.out.println("Login realizado com sucesso!");
                System.out.println("Bem-vindo, " + garcomLogado.getNome());
                return true;
            }
        }

        System.out.println("Login inválido!");
        return false;
    }

    // ========= MENU PRINCIPAL =========
    private static void menuPrincipal() {
        int opcao;

        do {
            System.out.println("\n=== MENU DO GARÇOM ===");
            System.out.println("1 - Gestão de Mesas");
            System.out.println("2 - Mesas Chamando");
            System.out.println("3 - Nova Comanda");
            System.out.println("4 - Andamento dos Pedidos");
            System.out.println("5 - Finalizar Comanda");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");

            opcao = Input.sc.nextInt();

            switch (opcao) {
                case 1 -> gestaoMesas();
                case 2 -> mesasChamando();
                case 3 -> novaComanda();
                case 4 -> andamentoPedidos();
                case 5 -> finalizarComanda();
                case 0 -> { }
                default -> System.out.println("Opção inválida!");
            }

        } while (opcao != 0);
    }

    // ========= GESTÃO DE MESAS =========
    private static void gestaoMesas() {
        System.out.println("\n--- GESTÃO DE MESAS ---");
        System.out.println("1 - Todas");
        System.out.println("2 - Livres");
        System.out.println("3 - Ocupadas");
        System.out.print("Opção: ");

        int op = Input.sc.nextInt();

        if (op == 1) MesaService.listarTodas();
        if (op == 2) MesaService.listarPorStatus(StatusMesa.LIVRE);
        if (op == 3) MesaService.listarPorStatus(StatusMesa.OCUPADA);
    }

    // ========= MESAS CHAMANDO =========
    private static void mesasChamando() {
        System.out.println("\n--- MESAS CHAMANDO GARÇOM ---");
        MesaService.listarPorStatus(StatusMesa.CHAMANDO);
    }

    // ========= NOVA COMANDA =========
    private static void novaComanda() {
        System.out.print("Número da mesa: ");
        int numero = Input.sc.nextInt();

        Mesa mesa = MesaService.buscar(numero);

        if (mesa == null) {
            System.out.println("Mesa não encontrada.");
            return;
        }

        if (mesa.getStatus() != StatusMesa.LIVRE) {
            System.out.println("Mesa não está disponível.");
            return;
        }

        comandaAtual = new Comanda(mesa);
        menuPedidos();
    }

    // ========= MENU DE PEDIDOS =========
    private static void menuPedidos() {
        int op;

        do {
            System.out.println("\n--- PEDIDOS ---");
            System.out.println("1 - Adicionar pedido");
            System.out.println("2 - Revisar pedidos");
            System.out.println("3 - Enviar para cozinha");
            System.out.println("0 - Voltar");
            System.out.print("Opção: ");

            op = Input.sc.nextInt();

            switch (op) {
                case 1 -> adicionarPedido();
                case 2 -> comandaAtual.revisarPedidos();
                case 3 -> comandaAtual.enviarParaCozinha();
                case 0 -> { }
                default -> System.out.println("Opção inválida!");
            }

        } while (op != 0);
    }

    // ========= ADICIONAR PEDIDO =========
    private static void adicionarPedido() {
        Input.sc.nextLine(); 

        System.out.print("Descrição do item: ");
        String desc = Input.sc.nextLine();

        System.out.print("Valor: ");
        double valor = Input.sc.nextDouble();

        comandaAtual.adicionarPedido(new Pedido(desc, valor));
        System.out.println("Pedido adicionado!");
    }

    // ========= ANDAMENTO =========
    private static void andamentoPedidos() {
        if (comandaAtual == null) {
            System.out.println("Nenhuma comanda ativa.");
            return;
        }

        System.out.println("\n--- ANDAMENTO DOS PEDIDOS ---");
        comandaAtual.revisarPedidos();
    }

    // ========= FINALIZAR =========
    private static void finalizarComanda() {
        if (comandaAtual == null) {
            System.out.println("Nenhuma comanda ativa.");
            return;
        }
       
        int numeroMesa = comandaAtual.getMesa().getNumero();
        double total = comandaAtual.getTotal();

        System.out.println("Mesa: " + numeroMesa);
        System.out.println("Total da comanda: R$ " + total);


        System.out.println("Forma de pagamento:");
        System.out.println("1 - PIX");
        System.out.println("2 - Dinheiro");
        System.out.println("3 - Cartão");
        System.out.print("Opção: ");

        int op = Input.sc.nextInt();

        PagamentoService pagamento =
                (op == 1) ? new PagamentoPix()
              : (op == 2) ? new PagamentoDinheiro()
                          : new PagamentoCartao();

        pagamento.pagar(total);

        comandaAtual.getMesa().liberar();
        comandaAtual = null;

        System.out.println("Comanda finalizada.");
    }
}
