package com.escola_lirios;

/**
 * Classe de teste para demonstrar o funcionamento do sistema
 * Use: javac com/escola_lirios/Teste.java com/escola_lirios/*.java
 *       java com.escola_lirios.Teste
 */
public class Teste {
    public static void main(String[] args) {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║   TESTE DO SISTEMA - ESCOLA LÍRIOS     ║");
        System.out.println("╚════════════════════════════════════════╝\n");

        // Criar escola
        Escola escola = new Escola("Lírios");
        System.out.println("✓ Escola " + escola.getNome() + " criada!\n");

        // ===== TESTE 1: CADASTRAR ALUNOS =====
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("TESTE 1: Cadastrando Alunos");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n");

        Aluno aluno1 = new Aluno("001", "João Silva");
        Aluno aluno2 = new Aluno("002", "Maria Santos");
        Aluno aluno3 = new Aluno("003", "Pedro Oliveira");

        escola.cadastrarAluno(aluno1);
        escola.cadastrarAluno(aluno2);
        escola.cadastrarAluno(aluno3);

        // Tentar cadastrar duplicado
        Aluno alunoDup = new Aluno("001", "João Duplicado");
        escola.cadastrarAluno(alunoDup);

        // ===== TESTE 2: CADASTRAR PROFESSORES =====
        System.out.println("\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("TESTE 2: Cadastrando Professores");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n");

        Professor prof1 = new Professor("P001", "Dr. Carlos", "Matemática");
        Professor prof2 = new Professor("P002", "Dra. Ana", "Português");
        Professor prof3 = new Professor("P003", "Mr. Tom", "Inglês");

        escola.cadastrarProfessor(prof1);
        escola.cadastrarProfessor(prof2);
        escola.cadastrarProfessor(prof3);

        // ===== TESTE 3: ADICIONAR NOTAS =====
        System.out.println("\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("TESTE 3: Adicionando Notas");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n");

        // João Silva
        aluno1.adicionarNota(new Nota("Matemática", 8.5));
        aluno1.adicionarNota(new Nota("Português", 9.0));
        aluno1.adicionarNota(new Nota("Inglês", 8.0));
        System.out.println("✓ Notas adicionadas para João Silva");

        // Maria Santos
        aluno2.adicionarNota(new Nota("Matemática", 7.5));
        aluno2.adicionarNota(new Nota("Português", 8.5));
        aluno2.adicionarNota(new Nota("Inglês", 7.0));
        System.out.println("✓ Notas adicionadas para Maria Santos");

        // Pedro Oliveira
        aluno3.adicionarNota(new Nota("Matemática", 6.0));
        aluno3.adicionarNota(new Nota("Português", 6.5));
        aluno3.adicionarNota(new Nota("Inglês", 5.5));
        System.out.println("✓ Notas adicionadas para Pedro Oliveira");

        // ===== TESTE 4: CALCULAR MÉDIAS =====
        System.out.println("\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("TESTE 4: Calculando Médias");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n");

        System.out.println("João Silva:");
        System.out.println("  Média: " + String.format("%.2f", aluno1.calcularMedia()));
        System.out.println("  Situação: " + aluno1.obterSituacao());

        System.out.println("\nMaria Santos:");
        System.out.println("  Média: " + String.format("%.2f", aluno2.calcularMedia()));
        System.out.println("  Situação: " + aluno2.obterSituacao());

        System.out.println("\nPedro Oliveira:");
        System.out.println("  Média: " + String.format("%.2f", aluno3.calcularMedia()));
        System.out.println("  Situação: " + aluno3.obterSituacao());

        // ===== TESTE 5: LISTAR ALUNOS COM NOTAS =====
        System.out.println("\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("TESTE 5: Listando Detalhes dos Alunos");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n");

        aluno1.listarNotas();
        aluno2.listarNotas();
        aluno3.listarNotas();

        // ===== TESTE 6: LISTAR TODOS OS ALUNOS =====
        System.out.println("\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("TESTE 6: Lista de Todos os Alunos");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        escola.listarAlunos();

        // ===== TESTE 7: LISTAR PROFESSORES =====
        System.out.println("\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("TESTE 7: Lista de Professores");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        escola.listarProfessores();

        // ===== TESTE 8: VALIDAÇÕES =====
        System.out.println("\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("TESTE 8: Validações");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n");

        // Nota inválida
        System.out.println("Tentando adicionar nota 15 (inválida):");
        Nota notaInvalida = new Nota("Matemática", 15);
        notaInvalida.setValor(15);
        // O método setValor validará

        // Aluno inexistente
        System.out.println("\nTentando buscar aluno inexistente:");
        Aluno alunoInexistente = escola.buscarAluno("999");
        if (alunoInexistente == null) {
            System.out.println("✓ Aluno não encontrado (como esperado)");
        }

        // ===== TESTE 9: RELATÓRIOS =====
        System.out.println("\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("TESTE 9: Relatórios");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n");

        System.out.println("Alunos Aprovados:");
        for (Aluno a : escola.getAlunos()) {
            if (a.obterSituacao().equals("APROVADO")) {
                System.out.println("  • " + a.getNome() + " (" + 
                                 String.format("%.2f", a.calcularMedia()) + ")");
            }
        }

        System.out.println("\nAlunos Reprovados:");
        for (Aluno a : escola.getAlunos()) {
            if (a.obterSituacao().equals("REPROVADO")) {
                System.out.println("  • " + a.getNome() + " (" + 
                                 String.format("%.2f", a.calcularMedia()) + ")");
            }
        }

        // ===== RESUMO FINAL =====
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║      RESUMO FINAL DO SISTEMA           ║");
        System.out.println("╚════════════════════════════════════════╝\n");

        System.out.println("Total de Alunos: " + escola.getAlunos().size());
        System.out.println("Total de Professores: " + escola.getProfessores().size());

        int aprovados = 0;
        int reprovados = 0;
        for (Aluno a : escola.getAlunos()) {
            if (a.obterSituacao().equals("APROVADO")) {
                aprovados++;
            } else {
                reprovados++;
            }
        }

        System.out.println("Alunos Aprovados: " + aprovados);
        System.out.println("Alunos Reprovados: " + reprovados);

        System.out.println("\n✓ Todos os testes executados com sucesso!\n");
    }
}
