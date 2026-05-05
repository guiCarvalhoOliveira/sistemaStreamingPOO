public class Player {
    private Conteudo conteudoAtual; 

    public String reproduzir(Conteudo x) {
        this.conteudoAtual = x; 
        return String.format("Reproduzindo %s...", conteudoAtual.getTitulo());
    }

    public String pausar() {
        if (this.conteudoAtual != null) {
            return String.format("%s pausado", this.conteudoAtual);
        }
        return "Nada está sendo reproduzido.";
    }
}