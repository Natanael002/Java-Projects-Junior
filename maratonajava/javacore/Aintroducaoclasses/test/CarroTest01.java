package academy.devdojo.maratonajava.javacore.Aintroducaoclasses.test;

import academy.devdojo.maratonajava.javacore.Aintroducaoclasses.dominio.Carro;

public class CarroTest01 {
    public static void main(String[] args) {
        Carro carro01 = new Carro();
        carro01.nome = "Hb20";
        carro01.modelo = "Sedan";
        carro01.ano = 2015;

        Carro carro02 = new Carro();
        carro02.nome = "Civic";
        carro02.modelo = "Sedan";
        carro02.ano = 2021;

        System.out.println("Carro 1: " + carro01.nome + " modelo: " + carro01.modelo + " ano: " +carro01.ano);
        System.out.println("Carro 2: " + carro02.nome + " modelo: " + carro02.modelo + " ano: " +carro02.ano);

    }
}
