import java.util.ArrayList;
import java.util.List;

public class Usuario {
    private String nome;
    private List<Conteudo> favoritos = new ArrayList<>();
    
    
    
    public Usuario(String nome) {
        this.nome = nome;
    }


    public String getNome() {
        return nome;
    }


    public void setNome(String nome) {
        this.nome = nome;
    }

    public void adicionarFav(Conteudo c){
        favoritos.add(c);
    }
    
    @Override
    public String toString() {

    String i = ""; 
    for (Conteudo listar : favoritos) {
    i = i + listar.toString() + "\n";
    }
    return i;
}

    
}
