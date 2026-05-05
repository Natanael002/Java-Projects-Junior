package academy.devdojo.maratonajava.introducao;

public class Aula05EstruturasCondicionais04Ex {
    public static void main(String[] args) {
        double salario = 25000;
        String saida;

        if (salario < 34712){
            double resultado = salario * 0.097;
            saida = "O imposto a ser pago é "+resultado;
        }else if(salario >= 34712 && salario < 68508){
            double resultado = salario * 0.3735;
            saida = "O imposto a ser pago é "+resultado;
        }else{
            double resultado = salario * 0.4950;
            saida = "O imposto a ser pago é "+resultado;
        }
        System.out.println(saida);
    }
}
