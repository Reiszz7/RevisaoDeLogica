import java.util.Scanner;

    public class exercicio01 {

        public static void main(String[] args) {

            Scanner scanner = new Scanner(System.in);

            System.out.print("Digite um número: ");
            double numero = scanner.nextDouble();

            if (numero == 0) {
                System.out.println("O número digitado é ZERO");
            } else if (numero > 0) {
                System.out.println("O número " + (int) numero + " é POSITIVO");
            } else {
                System.out.println("O número " + (int) numero + " é NEGATIVO");
            }

            scanner.close();
        }
    }




