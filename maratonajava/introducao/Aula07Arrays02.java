package academy.devdojo.maratonajava.introducao;

public class Aula07Arrays02 {
    public static void main(String[] args) {
        String [] nomes = new String[4];
        nomes [0] = "Goku";
        nomes [1] = "Naruto";
        nomes [2] = "Ash";
        nomes [3] = "Hinto";

        for (int i = 0; i < nomes.length; i++) {
            System.out.println(nomes[i]);
        }
    }
}
