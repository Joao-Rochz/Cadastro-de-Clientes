import Cadastro.cadastroCliente;
import Modelo.Cliente;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        cadastroCliente cadastro = new cadastroCliente();
        int opcao;

        do {
            System.out.println("\n=== Sistema de Cadastro de Clientes ===");
            System.out.println("1 - Cadastrar cliente");
            System.out.println("2 - Listar clientes");
            System.out.println("3 - Buscar cliente");
            System.out.println("4 - Editar cliente");
            System.out.println("5 - Remover cliente");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opcao: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Nome: ");
                    String nome = scanner.nextLine();

                    System.out.print("Telefone: ");
                    String telefone = scanner.nextLine();

                    System.out.print("Email: ");
                    String email = scanner.nextLine();

                    cadastro.cadastrarCliente(nome, telefone, email);
                    System.out.println("Cliente cadastrado com sucesso.");
                    break;

                case 2:
                    cadastro.listarClientes();
                    break;

                case 3:
                    System.out.print("Digite o ID do cliente: ");
                    int idBusca = scanner.nextInt();
                    scanner.nextLine();

                    Cliente clienteEncontrado = cadastro.buscarClientePorId(idBusca);

                    if (clienteEncontrado == null) {
                        System.out.println("Cliente nao encontrado.");
                    } else {
                        clienteEncontrado.exibirDados();
                    }
                    break;

                case 4:
                    System.out.print("Digite o ID do cliente: ");
                    int idEdicao = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Novo nome: ");
                    String novoNome = scanner.nextLine();

                    System.out.print("Novo telefone: ");
                    String novoTelefone = scanner.nextLine();

                    System.out.print("Novo email: ");
                    String novoEmail = scanner.nextLine();

                    boolean editado = cadastro.editarCliente(idEdicao, novoNome, novoTelefone, novoEmail);

                    if (editado) {
                        System.out.println("Cliente editado com sucesso.");
                    } else {
                        System.out.println("Cliente nao encontrado.");
                    }
                    break;

                case 5:
                    System.out.print("Digite o ID do cliente: ");
                    int idRemocao = scanner.nextInt();
                    scanner.nextLine();

                    boolean removido = cadastro.removerCliente(idRemocao);

                    if (removido) {
                        System.out.println("Cliente removido com sucesso.");
                    } else {
                        System.out.println("Cliente nao encontrado.");
                    }
                    break;

                case 0:
                    System.out.println("Sistema encerrado.");
                    break;

                default:
                    System.out.println("Opcao invalida.");
                    break;
            }
        } while (opcao != 0);

        scanner.close();
    }
}
