import model.*;
import proxy.FilmePremiumProxy;

public class Main {
    public static void main(String[] args) {
        Usuario u1 = new Usuario("Carlos", true);
        Usuario u2 = new Usuario("Ana", false);
        Usuario u3 = new Usuario("Marina", true);
        Usuario u4 = new Usuario("Pedro", false);
        Usuario u5 = new Usuario(null, false);
        Conteudo conteudo = new FilmePremiumProxy();
        conteudo.assistir(u1);
        conteudo.assistir(u2);
        conteudo.assistir(u3);
        conteudo.assistir(u4);
        conteudo.assistir(u5);
        }
    }
