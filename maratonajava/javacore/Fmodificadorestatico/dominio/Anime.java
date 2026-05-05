package academy.devdojo.maratonajava.javacore.Fmodificadorestatico.dominio;

public class Anime {
    private String nome;
    private static int[] episodios;
//    Bloco inicia
//    Espaço alocado
//    Cada atributo criado
//    Bloco executado?? só se sem static q puxa antes de tudo
//    Contrutor executado
    static {
        System.out.println("Dentro do bloco");
        episodios = new int[100];
        for (int i = 0; i < episodios.length; i++) {
            episodios[i] = i+1;
        }
    }

    static {
        System.out.println("Dentro do bloco 2");
    }
    static {
        System.out.println("Dentro do bloco 3");
    }
    {
        System.out.println("Dentro do bloco sem estatic");
    }


    public Anime(String nome){
        this.nome = nome;
    }

    public Anime(){
        for(int episodio: Anime.episodios){
            System.out.println(episodio + " ");
        }
        System.out.println();
    }

    public int[] getEpisodios() {
        return episodios;
    }

    public String getNome() {
        return nome;
    }
}
