package com.escola_lirios;

public class Nota {
    private String disciplina;
    private double valor;
    
    public Nota(String disciplina, double valor) {
        this.disciplina = disciplina;
        this.valor = valor;
    }
    
    public String getDisciplina() {
        return disciplina;
    }
    
    public double getValor() {
        return valor;
    }
    
    public void setValor(double valor) {
        if (valor >= 0 && valor <= 10) {
            this.valor = valor;
        } else {
            System.out.println("Nota deve estar entre 0 e 10!");
        }
    }
    
    @Override
    public String toString() {
        return "Nota{" +
                "disciplina='" + disciplina + '\'' +
                ", valor=" + valor +
                '}';
    }
}
