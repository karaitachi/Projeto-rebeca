package model;

public class Garcom extends Pessoa {

    public Garcom(String nome, String email, String senha) {
        super(nome, email, senha);
    }

    public boolean autenticar(String email, String senha) {
        return email != null && !email.isBlank();
    }
}
