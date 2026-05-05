public class Conteudo {
    private String titulo;
    private int duracao;
    private int classificacao;

    public Conteudo (String titulo, int duracao, int classificacao){
        this.titulo = titulo;
        this.duracao = duracao;
        this.classificacao = classificacao;

    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getDuracao() {
        return duracao;
    }

    public void setDuracao(int duracao) {
        this.duracao = duracao;
    }

    public int getClassificacao() {
        return classificacao;
    }

    public void setClassificacao(int classificacao) {
        this.classificacao = classificacao;
    }

    @Override
    public String toString(){
        return String.format("Título: %s\nDuração: %d\nClassificação: %d", titulo, duracao, classificacao);
    }
}
