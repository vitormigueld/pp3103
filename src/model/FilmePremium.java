package model;

public class FilmePremium implements Conteudo{
    public FilmePremium() {
    }

    public void assistir(Usuario usuario){
        System.out.println("Reproduzindo filme premium para " + usuario.getNome());
    }
}
