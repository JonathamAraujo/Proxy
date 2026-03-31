public class FilmePremiumProxy implements Conteudo{

    private final FilmePremium filmePremium;
    public FilmePremiumProxy(){
        filmePremium = new FilmePremium();
    }

    @Override
    public void assistir(Usuario usuario)throws IllegalArgumentException {
        if (usuario!=null){
            if (usuario.getPlano().equals("Premium")){
                System.out.println("Acesso permitido para: "+ usuario.getNome() + " com o plano: " + usuario.getPlano());
                filmePremium.assistir(usuario);
            }
            else {
                System.out.println("Acesso negado  para: "+ usuario.getNome() + " conteudo disponivel apenas para usuarios premium");
            }
        } else {throw new IllegalArgumentException("Usuario Invalido");

    }
}
}
