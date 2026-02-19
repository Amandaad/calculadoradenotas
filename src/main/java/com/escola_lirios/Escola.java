package com.escola_lirios;

import java.util.ArrayList;
import java.util.List;

public class Escola {
    private String nome;
    private List<Aluno> alunos;
    private List<Professor> professores;
    
    public Escola(String nome) {
        this.nome = nome;
        this.alunos = new ArrayList<>();
        this.professores = new ArrayList<>();
    }
    
    public String getNome() {
        return nome;
    }
    
    public void cadastrarAluno(Aluno aluno) {
        if (!existeAluno(aluno.getMatricula())) {
            alunos.add(aluno);
            System.out.println("✓ Aluno " + aluno.getNome() + " cadastrado com sucesso!");
        } else {
            System.out.println("✗ Aluno com matrícula " + aluno.getMatricula() + " já existe!");
        }
    }
    
    public void cadastrarProfessor(Professor professor) {
        if (!existeProfessor(professor.getId())) {
            professores.add(professor);
            System.out.println("✓ Professor " + professor.getNome() + " cadastrado com sucesso!");
        } else {
            System.out.println("✗ Professor com ID " + professor.getId() + " já existe!");
        }
    }
    
    public Aluno buscarAluno(String matricula) {
        for (Aluno aluno : alunos) {
            if (aluno.getMatricula().equals(matricula)) {
                return aluno;
            }
        }
        return null;
    }
    
    public Professor buscarProfessor(String id) {
        for (Professor professor : professores) {
            if (professor.getId().equals(id)) {
                return professor;
            }
        }
        return null;
    }
    
    private boolean existeAluno(String matricula) {
        return buscarAluno(matricula) != null;
    }
    
    private boolean existeProfessor(String id) {
        return buscarProfessor(id) != null;
    }
    
    public void listarAlunos() {
        if (alunos.isEmpty()) {
            System.out.println("Nenhum aluno cadastrado.");
            return;
        }
        
        System.out.println("\n========== ALUNOS DA ESCOLA " + nome.toUpperCase() + " ==========");
        for (Aluno aluno : alunos) {
            System.out.println(aluno);
        }
        System.out.println("=========================================");
    }
    
    public void listarProfessores() {
        if (professores.isEmpty()) {
            System.out.println("Nenhum professor cadastrado.");
            return;
        }
        
        System.out.println("\n========== PROFESSORES DA ESCOLA " + nome.toUpperCase() + " ==========");
        for (Professor professor : professores) {
            System.out.println(professor);
        }
        System.out.println("============================================");
    }
    
    public List<Aluno> getAlunos() {
        return alunos;
    }
    
    public List<Professor> getProfessores() {
        return professores;
    }
}
