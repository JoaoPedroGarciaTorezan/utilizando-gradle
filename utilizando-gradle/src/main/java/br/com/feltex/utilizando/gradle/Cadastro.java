package br.com.feltex.utilizando.gradle;

public class Cadastro {

    private String nome;
    private int idade;
    private String CPF;

    public Cadastro(String nome, int idade, String CPF) {
        // Lança exceção se o CPF for nulo ou vazio (usado pelo assertThrows)
        if (CPF == null || CPF.isBlank()) {
            throw new IllegalArgumentException("CPF não pode ser vazio ou nulo.");
        }
        // Lança exceção se a idade for negativa (usado pelo assertThrows)
        if (idade < 0) {
            throw new IllegalArgumentException("Idade não pode ser negativa.");
        }
        this.nome  = nome;
        this.idade = idade;
        this.CPF   = CPF;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public String getCPF() {
        return CPF;
    }

    // Retorna 1 se maior ou igual a 18, 0 se menor
    public int validacaoIdade(int idade) {
        if (idade < 18) {
            return 0;
        } else {
            return 1;
        }
    }

    // Retorna 14 se o CPF tiver tamanho correto, senão retorna o tamanho real
    public int verificaNumerosCPF(String CPF) {
        int quantidadeCaracteres = CPF.length();
        if (quantidadeCaracteres == 14) {
            return 14;
        } else {
            return quantidadeCaracteres;
        }
    }

    // Retorna true se o CPF passado for igual ao CPF deste cadastro
    public boolean verificaCPFIgual(String outroCPF) {
        return this.CPF.equals(outroCPF);
    }
}