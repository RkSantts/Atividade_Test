package br.com.lanche;

public class Usuario {
    private String nome;
    private int idade;
    private String email;

    public void cadastrar(String nome, int idade, String email) {
        if (!nomeValido(nome)) {
            return;
        }

        if (!validarEmail(email)) {
            return;
        }

        if (!isMaiorDeIdade(idade)) {
            return;
        }

        this.nome = nome;
        this.idade = idade;
        this.email = email;
    }

    public boolean isMaiorDeIdade(int idade) {
        return idade >= 18;
    }

    public boolean nomeValido(String nome) {
        return nome != null && !nome.trim().isEmpty();
    }

    public boolean validarEmail(String email) {
        return email != null && email.contains("@") && email.contains(".");
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
