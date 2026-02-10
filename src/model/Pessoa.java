package model;

public abstract class Pessoa {
    protected String nome;
    public String email;
    public String senha;

    public Pessoa(String nome, String email, String senha) {
        this.nome = nome;
        this.email = email;
        this.senha = senha;
    }

    public String getNome() {
        return nome;
    }
}
