public class App {
    public static void main(String[] args) throws Exception {
        Usuario eu = new Usuario("Guilherme");
        Conteudo filme = new Conteudo("Como treinar seu dragão", 124, 10);
        Conteudo serie = new Conteudo("The Boys", 500, 18);
        Player mp4 = new Player();
        eu.adicionarFav(serie);
        System.out.print(mp4.reproduzir(filme));
        
        
    }
    

}
