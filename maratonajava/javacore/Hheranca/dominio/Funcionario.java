package academy.devdojo.maratonajava.javacore.Hheranca.dominio;

public class Funcionario extends Pessoa {
    private double salario;

    static{
        System.out.println("Dentro do estatico de Funcionario");
    }
    {
        System.out.println("Dentro do inic de Funcionario");
    }
    {
        System.out.println("Dentro do inic de Funcionario 2");
    }


    public Funcionario(String nome){
        super(nome);
        System.out.println("Dentro do const de funcionario");
    }

    public void imprime(){
        super.imprime();
        System.out.println(this.salario);
    }

    public void relatorioPagamento(){
        System.out.println("Eu "+this.getNome()+" Recebi o salário de "+this.salario);
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }
}
