package academy.devdojo.maratonajava.javacore.Hheranca.test;

import academy.devdojo.maratonajava.javacore.Hheranca.dominio.Endereco;
import academy.devdojo.maratonajava.javacore.Hheranca.dominio.Funcionario;
import academy.devdojo.maratonajava.javacore.Hheranca.dominio.Pessoa;

public class HerancaTest01 {
    public static void main(String[] args) {
        Endereco endereco = new Endereco();
        endereco.setRua("Rua 3");
        endereco.setCep("124321421");
        Pessoa pessoa = new Pessoa("Luiz Claudio");
        pessoa.setCpf("432432423");
        pessoa.setEndereco(endereco);

        pessoa.imprime();

        Funcionario funcionario = new Funcionario("Luiz Claudio");
        funcionario.setCpf("423532234");
        funcionario.setEndereco(endereco);
        funcionario.setSalario(43245);
        System.out.println("----------");
        funcionario.imprime();
    }
}
