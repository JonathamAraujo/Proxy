//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Conteudo conteudo= new FilmePremiumProxy();
        Usuario usuarioteste= new Usuario("Jhow","Premium");
        conteudo.assistir(usuarioteste);


        Usuario usuarioteste2= new Usuario("Beatriz Passos","Basico");
        conteudo.assistir(usuarioteste2);

        Usuario usuarioteste3= new Usuario("Nydson","Premium");
        conteudo.assistir(usuarioteste3);

        Usuario usuarioteste4= new Usuario("Taco","Basico");
        conteudo.assistir(usuarioteste4);

        try  {
            conteudo.assistir(null);
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        }
        }
        }

