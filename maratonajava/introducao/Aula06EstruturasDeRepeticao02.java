package academy.devdojo.maratonajava.introducao;

public class Aula06EstruturasDeRepeticao02 {
    public static void main(String[] args) {
//        long count = 0;
//        do{
//            System.out.println("Numero par "+count);
//            count += 2;
//        } while (count <= 1000000);

        for (int i = 0; i <= 1000000; i++) {
            if (i % 2 == 0){
                System.out.println(i);
            }
        }
    }
}
