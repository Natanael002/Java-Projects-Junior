package academy.devdojo.maratonajava.introducao;

public class Aula05EstruturasCondicionais03 {
    public static void main(String[] args) {
        // Doar se salario > 5000
        double salario = 20000;
        String resultado = salario > 5000 ? "Eu vou doar 500 pro Dev" : "Ainda não tenho condições";
        System.out.println(resultado);
    }
}
