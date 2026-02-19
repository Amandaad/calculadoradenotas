package com.escola_lirios;

import java.util.Scanner;

public class SistemaNotas {
    private static Escola escola;
    private static Scanner scanner;
    
    public static void main(String[] args) {
        escola = new Escola("Lírios");
        scanner = new Scanner(System.in);
        
        boolean running = true;
        while (running) {
            exibirMenuPrincipal();
            int opcao = obterOpcao();
            
            switch (opcao) {
                case 1:
                    menuAlunos();
                    break;
                case 2:
                    menuProfessores();
                    break;
                case 3:
                    menuNotas();
                    break;
                case 4:
                    menuRelatorios();
                    break;
                case 5:
                    running = false;
                    System.out.println("\n✓ Sistema finalizado. Até logo!");
                    break;
                default:
                    System.out.println("✗ Opção inválida!");
            }
        }
        
        scanner.close();
    }
    
    private static void exibirMenuPrincipal() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║    SISTEMA DE NOTAS - ESCOLA LÍRIOS    ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.println("1. Gerenciar Alunos");
        System.out.println("2. Gerenciar Professores");
        System.out.println("3. Inserir Notas");
        System.out.println("4. Relatórios e Consultas");
        System.out.println("5. Sair");
        System.out.print("\nEscolha uma opção: ");
    }
    
    private static void menuAlunos() {
        boolean voltar = false;
        while (!voltar) {
            System.out.println("\n--- GERENCIAR ALUNOS ---");
            System.out.println("1. Cadastrar Aluno");
            System.out.println("2. Listar Alunos");
            System.out.println("3. Ver Notas de um Aluno");
            System.out.println("4. Voltar");
            System.out.print("Escolha uma opção: ");
            
            int opcao = obterOpcao();
            switch (opcao) {
                case 1:
                    cadastrarAluno();
                    break;
                case 2:
                    escola.listarAlunos();
                    break;
                case 3:
                    verNotasAluno();
                    break;
                case 4:
                    voltar = true;
                    break;
                default:
                    System.out.println("✗ Opção inválida!");
            }
        }
    }
    
    private static void menuProfessores() {
        boolean voltar = false;
        while (!voltar) {
            System.out.println("\n--- GERENCIAR PROFESSORES ---");
            System.out.println("1. Cadastrar Professor");
            System.out.println("2. Listar Professores");
            System.out.println("3. Voltar");
            System.out.print("Escolha uma opção: ");
            
            int opcao = obterOpcao();
            switch (opcao) {
                case 1:
                    cadastrarProfessor();
                    break;
                case 2:
                    escola.listarProfessores();
                    break;
                case 3:
                    voltar = true;
                    break;
                default:
                    System.out.println("✗ Opção inválida!");
            }
        }
    }
    
    private static void menuNotas() {
        boolean voltar = false;
        while (!voltar) {
            System.out.println("\n--- INSERIR NOTAS ---");
            System.out.println("1. Adicionar Nota a um Aluno");
            System.out.println("2. Voltar");
            System.out.print("Escolha uma opção: ");
            
            int opcao = obterOpcao();
            switch (opcao) {
                case 1:
                    adicionarNota();
                    break;
                case 2:
                    voltar = true;
                    break;
                default:
                    System.out.println("✗ Opção inválida!");
            }
        }
    }
    
    private static void menuRelatorios() {
        boolean voltar = false;
        while (!voltar) {
            System.out.println("\n--- RELATÓRIOS E CONSULTAS ---");
            System.out.println("1. Listar Alunos Aprovados");
            System.out.println("2. Listar Alunos Reprovados");
            System.out.println("3. Ver Média de um Aluno");
            System.out.println("4. Voltar");
            System.out.print("Escolha uma opção: ");
            
            int opcao = obterOpcao();
            switch (opcao) {
                case 1:
                    listarAprovados();
                    break;
                case 2:
                    listarReprovados();
                    break;
                case 3:
                    verMediaAluno();
                    break;
                case 4:
                    voltar = true;
                    break;
                default:
                    System.out.println("✗ Opção inválida!");
            }
        }
    }
    
    private static void cadastrarAluno() {
        System.out.print("\nMatrícula: ");
        String matricula = scanner.nextLine();
        
        System.out.print("Nome do Aluno: ");
        String nome = scanner.nextLine();
        
        Aluno aluno = new Aluno(matricula, nome);
        escola.cadastrarAluno(aluno);
    }
    
    private static void cadastrarProfessor() {
        System.out.print("\nID do Professor: ");
        String id = scanner.nextLine();
        
        System.out.print("Nome do Professor: ");
        String nome = scanner.nextLine();
        
        System.out.print("Disciplina: ");
        String disciplina = scanner.nextLine();
        
        Professor professor = new Professor(id, nome, disciplina);
        escola.cadastrarProfessor(professor);
    }
    
    private static void adicionarNota() {
        System.out.print("\nMatrícula do Aluno: ");
        String matricula = scanner.nextLine();
        
        Aluno aluno = escola.buscarAluno(matricula);
        if (aluno == null) {
            System.out.println("✗ Aluno não encontrado!");
            return;
        }
        
        System.out.print("Disciplina: ");
        String disciplina = scanner.nextLine();
        
        System.out.print("Nota (0-10): ");
        double valor = obterDouble();
        
        if (valor < 0 || valor > 10) {
            System.out.println("✗ Nota deve estar entre 0 e 10!");
            return;
        }
        
        Nota nota = new Nota(disciplina, valor);
        aluno.adicionarNota(nota);
        System.out.println("✓ Nota adicionada com sucesso!");
    }
    
    private static void verNotasAluno() {
        System.out.print("\nMatrícula do Aluno: ");
        String matricula = scanner.nextLine();
        
        Aluno aluno = escola.buscarAluno(matricula);
        if (aluno == null) {
            System.out.println("✗ Aluno não encontrado!");
            return;
        }
        
        aluno.listarNotas();
    }
    
    private static void verMediaAluno() {
        System.out.print("\nMatrícula do Aluno: ");
        String matricula = scanner.nextLine();
        
        Aluno aluno = escola.buscarAluno(matricula);
        if (aluno == null) {
            System.out.println("✗ Aluno não encontrado!");
            return;
        }
        
        System.out.println("\n--- " + aluno.getNome() + " ---");
        System.out.println("Média: " + String.format("%.2f", aluno.calcularMedia()));
        System.out.println("Situação: " + aluno.obterSituacao());
    }
    
    private static void listarAprovados() {
        System.out.println("\n========== ALUNOS APROVADOS ==========");
        boolean encontrados = false;
        
        for (Aluno aluno : escola.getAlunos()) {
            if (aluno.obterSituacao().equals("APROVADO")) {
                System.out.println("• " + aluno.getNome() + " - Média: " + 
                                 String.format("%.2f", aluno.calcularMedia()));
                encontrados = true;
            }
        }
        
        if (!encontrados) {
            System.out.println("Nenhum aluno aprovado.");
        }
        System.out.println("========================================");
    }
    
    private static void listarReprovados() {
        System.out.println("\n========== ALUNOS REPROVADOS ==========");
        boolean encontrados = false;
        
        for (Aluno aluno : escola.getAlunos()) {
            if (aluno.obterSituacao().equals("REPROVADO")) {
                System.out.println("• " + aluno.getNome() + " - Média: " + 
                                 String.format("%.2f", aluno.calcularMedia()));
                encontrados = true;
            }
        }
        
        if (!encontrados) {
            System.out.println("Nenhum aluno reprovado.");
        }
        System.out.println("=========================================");
    }
    
    private static int obterOpcao() {
        try {
            int opcao = Integer.parseInt(scanner.nextLine());
            return opcao;
        } catch (NumberFormatException e) {
            return -1;
        }
    }
    
    private static double obterDouble() {
        try {
            return Double.parseDouble(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
