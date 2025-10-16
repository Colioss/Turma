package org.example;

import java.util.InputMismatchException;

public class MainAlunos {
    private static final TurmaManager manager = new TurmaManager("turma.xml");
    private static final Scanner sc = new Scanner(System.in);
    private static Turma turma;

    public static void main(String[] args) {
        turma = manager.carregar();
        System.out.println("Sistema de Gerenciamento de Alunos e Notas");
        System.out.println(turma.getAlunos().size() + " aluno(s) carregado(s).");

        int opt = 0;
        while (opcao != 5) {
            exibirMenu();
            try {
                opt = sc.nextInt();
                sc.nextLine();
                switch (opt) {
                    case 1:
                        adicionarAluno();
                        break;
                    case 2:
                        listarAlunos();
                        break;
                    case 3:
                        adicionarNotaAluno();
                        break;
                    case 4:
                        removerAluno();
                        break;
                    case 5:
                        System.out.println("Salvando dados e encerrando...");
                        break;
                    default:
                        System.out.println("Opção inválida!");
                        break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Erro: Entrada inválida. Por favor, digite um número.");
                sc.nextLine();
            }
        }
        manager.salvar(turma);
        System.out.println("Dados salvos com sucesso em 'turma.xml'.");
    }

    private static void exibirMenu() {
        System.out.println("""
                Menu
                1. Adicionar Aluno
                2. Listar Alunos e médias
                3. Adicionar nota e um Aluno
                4. Remover Aluno
                5. Sair e Salvar
                Escolha uma opção: """);
    }

    private static void adicionarAluno() {
        System.out.println("\nAdicionar Novo Aluno");
        System.out.print("Nome do Aluno: ");
        String nome = sc.nextLine();

        if (turma.getAlunos().stream().anyMatch(a -> a.getNome().equalsIgnoreCase(nome))) {
            System.out.println("Erro: já existe um aluno com este nome.");
            return;
        }

        Aluno novoAluno = new Aluno(nome);
        System.out.println("Digite as notas. Digite -1 para terminar.");
        double nota = 0;
        while (true) {
            System.out.print("Nota: ");
            try {
                nota = sc.nextDouble();
                if (nota == -1) {
                    break;
                }
                if (nota >= 0 && <= 10) {
                    novoAluno.adicionarNota(nota);
                } else {
                    System.out.println("Nota inválida. Deve ser entre 0 e 10.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida. Por favor, digite um número.");
                sc.next();
            }
        }
        sc.nextLine();
        turma.getAlunos().add(novoAluno);
        System.out.println("Aluno " + nome + "adicionado com sucesso!");
    }

    private static void listarAlunos() {
        System.out.println("\nLista de Alunos na Turma");
        if (turma.getAlunos().isEmpty()) {
            System.out.println("Nenhum aluno cadastrado.");
        } else {
            turma.getAlunos().forEach(System.out::println);
        }
    }

    private static void adicionarNotaAluno() {
        System.out.println("\nAdicionar Nota a um Aluno");
        System.out.print("Digite o nome do aluno: ");
        String nome = sc.nextLine();
        Optional<Aluno> alunoOpt = turma.getAlunos().stream()
                .filter(a -> a.getNome().equalsIgnoreCase(nome))
                .findFirst();

        if (alunoOpt.isPresent()) {
            Aluno aluno = alunoOpt.get();
            System.out.println("Digite a nova nota para " + aluno.getNome() + ": ");
            try {
                double novaNota = sc.nextDouble();
                sc.nextLine();
                if (novaNota >= 0 && novaNota <= 10) {
                    aluno.adicionarNota(novaNota);
                    System.out.println("Nota adicionada com sucesso!");
                } else {
                    System.out.println("Nota inválida. Deve ser entre 0 e 10.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida. Digite um número.");
                sc.nextLine();
            }
        } else {
            System.out.println("Aluno não encontrado");
        }
    }

    private static void removerAluno() {
        System.out.println("Remover aluno");
        System.out.print("Digite o nome exato do aluno a ser removido: ");
        String nome = sc.nextLine();

        boolean removido = turma.getAlunos().removeIf(a -> a.getNome().equalsIgnoreCase(nome));

        if (removido) {
            System.out.println("Aluno removido com sucesso!");
        } else {
            System.out.println("Aluno não encontrado.");
        }
    }
}



