package br.com.feltex.utilizando.gradle;


public class Cadastro {

    private String nome;
    private int idade;
    private String CPF;

    public Cadastro(String nome, int idade, String CPF) {
        this.nome = nome;
        this.idade = idade;
        this.CPF = CPF;
    }

    public int getIdade() {
        return idade;
    }

    public String getCPF() {
        return CPF;
    }

    public int validacaoIdade(int idade) {
        if (idade < 18) {
            return 0;
        } else return 1;
    }

    public int verificaNumerosCPF(String CPF) {
        // Implementar lógica de verificação de CPF
        int quantidadeCaracteres = CPF.length();
        if (quantidadeCaracteres == 14) {
            return 14;
        } else return quantidadeCaracteres;
    }

    public boolean verificaCPFeIgual(String CPF) {
        // Implementar lógica de verificação de CPF
        if (CPF.equals("677.123.456-78")) {
            return true;
        } else return false;
    }



}   
