package com.escola_lirios;

import java.util.ArrayList;
import java.util.List;

public class Aluno {
    private String matricula;
    private String nome;
    private List<Nota> notas;
    
    public Aluno(String matricula, String nome) {
        this.matricula = matricula;
        this.nome = nome;
        this.notas = new ArrayList<>();
    }
    
    public String getMatricula() {
        return matricula;
    }
    
    public String getNome() {
        return nome;
    }
    
    public void adicionarNota(Nota nota) {
        this.notas.add(nota);
    }
    
    public List<Nota> getNotas() {
        return notas;
    }
    
    public double calcularMedia() {
        if (notas.isEmpty()) {
            return 0;
        }
        
        double soma = 0;
        for (Nota nota : notas) {
            soma += nota.getValor();
        }
        return soma / notas.size();
    }
    
    public String obterSituacao() {
        double media = calcularMedia();
        if (media >= 7.0) {
            return "APROVADO";
        } else {
            return "REPROVADO";
        }
    }
    
    public void listarNotas() {
        if (notas.isEmpty()) {
            System.out.println("Nenhuma nota registrada.");
            return;
        }
        
        System.out.println("\n--- Notas de " + nome + " ---");
        for (Nota nota : notas) {
            System.out.println("Disciplina: " + nota.getDisciplina() + 
                             " | Valor: " + String.format("%.2f", nota.getValor()));
        }
        System.out.println("Média: " + String.format("%.2f", calcularMedia()));
        System.out.println("Situação: " + obterSituacao());
    }
    
    @Override
    public String toString() {
        return "Aluno{" +
                "matricula='" + matricula + '\'' +
                ", nome='" + nome + '\'' +
                ", média=" + String.format("%.2f", calcularMedia()) +
                ", situação=" + obterSituacao() +
                '}';
    }
}
