package proxy;
import model.*;

public class FilmePremiumProxy implements Conteudo{
    private final FilmePremium filmePremium ;

    public FilmePremiumProxy() {

        this.filmePremium = new FilmePremium();
    }

    @Override
    public void assistir(Usuario usuario) {
        if (usuario.getNome() != null) {
            if (usuario.isPremium()) {
                System.out.println("Acesso liberado para " + usuario.getNome());
                filmePremium.assistir(usuario);
            } else {
                System.out.println("Acesso negado para " + usuario.getNome());
            }
        } else {
            throw new IllegalArgumentException("Usuario Invalido");
        }
    }
}
