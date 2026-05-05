package academy.devdojo.maratonajava.introducao;

public class Aula02TiposPrimitivos {
    public static void main(String[] args) {
        // int, double, float, char, byte, short, long, boolean
        int age = (int) 10000000000L;
        long numeroGrande = 1000000L;
        double salarioDouble = 200.0D;
        float salarioFloat = 2500F;
        byte idadeByte = 127;
        short idadeShort = 10;
        boolean verdadeiro = true;
        boolean falso = false;
        char charactere = 'M';
        String nome = "Meu nome é Natan";

        System.out.println("Idade da criança: "+age);
        System.out.println("Idade é "+age+" anos");
        System.out.println(nome);
    }
}
