package academy.devdojo.maratonajava.introducao;

public class Aula04Operadores {
    private static float valorPlaystation;

    public static void main(String[] args) {
        int a = 24;
        int b = 13;
        int resultado = a*b;
        double divisao  = a / b;
        System.out.println(a-b);
        System.out.println(a+b);
        System.out.println(resultado);
        System.out.println(divisao);

        // %
        int resto = 20 % 2;
        System.out.println(resto);

        //< > <= >= == !=
        boolean isDezMaiorQueVinte = 10 > 20;
        boolean isDezMenorQueVinte = 10 < 20;
        boolean isDezIgualQueVinte = 10 == 20;
        boolean isDezIgualDez = 10 == 10;
        boolean isDezDiferenteDez = 10 != 10;

        System.out.println("10 maior que 20? "+ isDezMaiorQueVinte);
        System.out.println("10 menor que 20? "+ isDezMenorQueVinte);
        System.out.println("10 igual a 20? "+ isDezIgualQueVinte);
        System.out.println("10 igual a 10? "+ isDezIgualDez);
        System.out.println("10 diferente de 10? "+ isDezDiferenteDez);

        // Lógicos && (AND) || (or) ! (NOT)
        int idade = 29;
        float salario = 3500F;
        boolean isDentroDaLeiMaiorQueTrinta = idade > 30 && salario >= 4612;
        boolean isDentroDaLeiMenorQueTrinta = idade < 30 && salario >= 3381;
        
        System.out.println("isDentroDaLeiMaiorQueTrinta "+isDentroDaLeiMaiorQueTrinta);
        System.out.println("isDentroDaLeiMenorQueTrinta "+isDentroDaLeiMenorQueTrinta);

        double valorTotalContaCorrente = 200;
        double valorTotalContaPoupanca = 10000;
        float valorPlaystation = 5000F;
        boolean isPlaystationCincoCompravel = valorTotalContaCorrente > valorPlaystation || valorTotalContaPoupanca > valorPlaystation;
        System.out.println("isPlaystationCincoCompravel "+isPlaystationCincoCompravel);

        // = += -= *= /= %=
        double bonus = 1800;
        bonus += 1000;
        bonus -= 1000;
        bonus *= 2;
        bonus /= 2;
        bonus %= 2;
        System.out.println(bonus);

        //
        int contador = 0;
        contador += 1;
        contador++;
        contador--;
        ++contador;
        --contador;
        System.out.println(contador);
    }
}
