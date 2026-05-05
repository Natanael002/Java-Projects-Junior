package academy.devdojo.maratonajava.javacore.Bintroducaometodos.test;

import academy.devdojo.maratonajava.javacore.Bintroducaometodos.dominio.Pessoa;

public class PessoaTest01 {
    public static void main(String[] args) {
        Pessoa pessoa = new Pessoa();
//        pessoa.nome = "Flauts";
//        pessoa.idade = 52;
        pessoa.setNome("Flauts");
        pessoa.setIdade(32);
        pessoa.imprime();
    }
}
