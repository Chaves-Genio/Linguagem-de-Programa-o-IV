package ao.universidade.poo.biblioteca;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class BibliotecaApp {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Biblioteca biblioteca = new Biblioteca();

        int opcao;

        do {

            System.out.println("------- SISTEMA DE BIBLIOTECA -----");
            System.out.println("1 - Cadastrar livro");
            System.out.println("2 - Listar livros");
            System.out.println("3 - Emprestar livro");
            System.out.println("4 - Devolver livro");
            System.out.println("5 - Sair");
            System.out.print("Escolha uma Opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {

                case 1:

                    System.out.print("Título: ");
                    String titulo = scanner.nextLine();

                    System.out.print("Autor: ");
                    String autor = scanner.nextLine();

                    System.out.print("ISBN: ");
                    String isbn = scanner.nextLine();

                    biblioteca.adicionarLivro(new Livro(titulo, autor, isbn));

                    System.out.println("Livro cadastrado!");
                    break;

                case 2:
                    biblioteca.listarLivros();
                    break;

                //EMPRÉSTIMO COM DADOS DO ALUNO
                case 3:

                    System.out.print("Título do livro: ");
                    Livro livroEmp = biblioteca.buscarPorTitulo(scanner.nextLine());

                    if (livroEmp == null) {
                        System.out.println("Livro não encontrado.");
                        break;
                    }

                    System.out.print("Nome do aluno: ");
                    String nome = scanner.nextLine();

                    System.out.print("Matrícula: ");
                    String matricula = scanner.nextLine();

                    System.out.print("Curso: ");
                    String curso = scanner.nextLine();

                    Aluno aluno = biblioteca.registrarOuObterAluno(nome, matricula, curso);

                    if (aluno.matricularLivro(livroEmp)) {
                        System.out.println("Empréstimo realizado com sucesso!");
                        System.out.println("Data: " + LocalDate.now());
                    } else {
                        System.out.println("Não foi possível emprestar.");
                    }

                    break;

                //DEVOLUÇÃO COM DATA MANUAL
                case 4:

                    System.out.print("Título do livro: ");
                    Livro livroDev = biblioteca.buscarPorTitulo(scanner.nextLine());

                    if (livroDev == null) {
                        System.out.println("Livro não encontrado.");
                        break;
                    }

                    System.out.print("Data de devolução (AAAA-MM-DD): ");
                    LocalDate dataDevolucao = LocalDate.parse(scanner.nextLine());

                    // marca devolução manual
                    livroDev.devolver();

                    long atraso = ChronoUnit.DAYS.between(
                            LocalDate.now().plusDays(7),
                            dataDevolucao
                    );

                    if (atraso > 0) {
                        System.out.println("ATRASO: " + atraso + " dias");
                    } else {
                        System.out.println("Devolução dentro do prazo.");
                    }

                    break;

                case 5:
                    System.out.println("Sistema encerrado.");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }

        } while (opcao != 5);

        scanner.close();
    }
}