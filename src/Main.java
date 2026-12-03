import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GestorPedidos gestor = new GestorPedidos();
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n===== GESTOR DE PEDIDOS =====");
            System.out.println("1 - Cadastrar fornecedor");
            System.out.println("2 - Criar pedido");
            System.out.println("3 - Adicionar item a um pedido");
            System.out.println("4 - Listar pedidos");
            System.out.println("5 - Aprovar pedido");
            System.out.println("6 - Receber pedido");
            System.out.println("7 - Remover pedido");
            System.out.println("8 - Listar por status");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            try {
                opcao = Integer.parseInt(sc.nextLine());

                switch (opcao) {
                    case 1: {
                        System.out.print("Nome: ");
                        String nome = sc.nextLine();
                        System.out.print("CNPJ (14 dígitos): ");
                        String cnpj = sc.nextLine();
                        gestor.cadastrarFornecedor(nome, cnpj);
                        System.out.println("Fornecedor cadastrado!");
                        break;
                    }

                    case 2: {
                        System.out.print("CNPJ do fornecedor: ");
                        String cnpj = sc.nextLine();
                        PedidoCompra pedido = gestor.criarPedido(cnpj);
                        System.out.println("Pedido criado com id " + pedido.getId());
                        break;
                    }

                    case 3: {
                        System.out.print("Id do pedido: ");
                        int id = Integer.parseInt(sc.nextLine());
                        PedidoCompra pedido = gestor.buscarPorId(id);

                        System.out.print("Descrição do item: ");
                        String descricao = sc.nextLine();
                        System.out.print("Quantidade: ");
                        int quantidade = Integer.parseInt(sc.nextLine());
                        System.out.print("Valor unitário (use ponto, ex: 2.50): ");
                        double valor = Double.parseDouble(sc.nextLine());

                        pedido.adicionarItem(new Item(descricao, quantidade, valor));
                        System.out.println("Item adicionado!");
                        break;
                    }

                    case 4: {
                        ArrayList<PedidoCompra> lista = gestor.listarTodos();
                        if (lista.isEmpty()) {
                            System.out.println("Nenhum pedido cadastrado.");
                        }
                        for (PedidoCompra p : lista) {
                            System.out.println(p);
                            System.out.println("----------");
                        }
                        break;
                    }

                    case 5: {
                        System.out.print("Id do pedido a aprovar: ");
                        int id = Integer.parseInt(sc.nextLine());
                        gestor.aprovarPedido(id);
                        System.out.println("Pedido aprovado!");
                        break;
                    }

                    case 6: {
                        System.out.print("Id do pedido recebido: ");
                        int id = Integer.parseInt(sc.nextLine());
                        gestor.receberPedido(id);
                        System.out.println("Pedido marcado como recebido!");
                        break;
                    }

                    case 7: {
                        System.out.print("Id do pedido a remover: ");
                        int id = Integer.parseInt(sc.nextLine());
                        gestor.removerPedido(id);
                        System.out.println("Pedido removido!");
                        break;
                    }

                    case 8: {
                        System.out.println("1 - ABERTO | 2 - APROVADO | 3 - RECEBIDO");
                        System.out.print("Escolha o status: ");
                        int escolha = Integer.parseInt(sc.nextLine());
                        StatusPedido filtro;

                        switch (escolha) {
                            case 1:
                                filtro = StatusPedido.ABERTO;
                                break;
                            case 2:
                                filtro = StatusPedido.APROVADO;
                                break;
                            case 3:
                                filtro = StatusPedido.RECEBIDO;
                                break;
                            default:
                                throw new IllegalArgumentException("Status inválido");
                        }

                        ArrayList<PedidoCompra> filtrados = gestor.listarPorStatus(filtro);
                        if (filtrados.isEmpty()) {
                            System.out.println("Nenhum pedido com status " + filtro);
                        }
                        for (PedidoCompra p : filtrados) {
                            System.out.println(p);
                            System.out.println("----------");
                        }
                        break;
                    }

                    case 0:
                        System.out.println("Saindo...");
                        break;

                    default:
                        System.out.println("Opção inválida!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Digite apenas números!");
                opcao = -1;
            } catch (IllegalArgumentException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }

        sc.close();
    }
}