package academy.devdojo.maratonajava.javacore.Bintroducaometodos.test;

import academy.devdojo.maratonajava.javacore.Bintroducaometodos.dominio.Estudante;
import academy.devdojo.maratonajava.javacore.Bintroducaometodos.dominio.ImpressoraEstudante;

public class EstudanteTest02 {
    public static void main(String[] args) {
        Estudante estudante1 = new Estudante();
        Estudante estudante2 = new Estudante();

        estudante1.nome = "Kleber";
        estudante1.idade = 23;
        estudante1.sexo = 'M';

        estudante2.nome = "Claudia";
        estudante2.idade = 43;
        estudante2.sexo = 'F';

        estudante1.imprime();
        estudante2.imprime();
    }
}
