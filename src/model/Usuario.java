package model;

public class Usuario {
    private String nome;
    private boolean Premium;

    public Usuario(String nome, boolean premium) {
        this.nome = nome;
        Premium = premium;
    }

    public String getNome() {
        return nome;
    }

    public boolean isPremium() {
        return Premium;
    }
}
