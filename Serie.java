public class Serie extends Conteudo{
    private int numeroTemporadas;
    private int numeroEpisodios;

    public Serie (int numeroTemporadas, int numeroEpisodios, String titulo, int duracao, int classificacao){
        super(titulo, duracao, classificacao);
        this.numeroTemporadas = numeroTemporadas;
        this.numeroEpisodios = numeroEpisodios;
    }

}
