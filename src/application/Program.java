package application;

import entities.Product;
import exceptions.ProductExceptions;
import services.ProductService;

import java.util.Locale;
import java.util.Scanner;

public class Program {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        ProductService service = new ProductService();

        int opcao;

        do {

            System.out.println("""
                    
                    ========= MENU =========
                    1 - Adicionar Produto
                    2 - Listar Produtos
                    3 - Buscar Produto
                    4 - Remover Produto
                    0 - Sair
                    """);

            System.out.print("Escolha: ");

            try {

                opcao = Integer.parseInt(sc.nextLine());

                switch (opcao) {

                    case 1 -> {

                        System.out.print("ID: ");
                        Integer id = Integer.parseInt(sc.nextLine());

                        System.out.print("Nome: ");
                        String nome = sc.nextLine();

                        System.out.print("Preço: ");
                        Double preco = Double.parseDouble(sc.nextLine());

                        service.adicionar(new Product(id, nome, preco));

                        System.out.println("Produto cadastrado!");
                    }

                    case 2 -> {

                        if (service.listar().isEmpty()) {
                            System.out.println("Nenhum produto cadastrado.");
                        } else {
                            service.listar().forEach(System.out::println);
                        }

                    }

                    case 3 -> {

                        System.out.print("ID: ");
                        Integer id = Integer.parseInt(sc.nextLine());

                        System.out.println(service.buscar(id));

                    }

                    case 4 -> {

                        System.out.print("ID: ");
                        Integer id = Integer.parseInt(sc.nextLine());

                        service.remover(id);

                        System.out.println("Produto removido.");

                    }

                    case 0 ->
                            System.out.println("Programa encerrado.");

                    default ->
                            System.out.println("Opção inválida.");

                }

            } catch (ProductExceptions e) {

                System.out.println(e.getMessage());

                System.out.println(" ");

                System.out.println("Digite um valor válido.");

                opcao = -1;

            }

        } while (opcao != 0);

        sc.close();

    }

}