public class Filme extends Conteudo{
    private String genero;

    public Filme(String titulo, int duracao, int classificacao, String genero){
        super(titulo, duracao, classificacao);
        this.genero = genero;
    }
}
