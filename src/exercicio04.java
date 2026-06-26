import java.util.Scanner;

public class exercicio04 {

    public static boolean ehPar(int numero) {
        return numero % 2 == 0;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int contadorPares = 0;
        int contadorImpares = 0;

        for (int i = 1; i <= 10; i++) {
            System.out.print("Digite o " + i + "º número: ");
            int numero = scanner.nextInt();

            if (ehPar(numero)) {
                contadorPares++;
            } else {
                contadorImpares++;
            }
        }

        System.out.println("Números pares:   " + contadorPares);
        System.out.println("Números ímpares: " + contadorImpares);

        scanner.close();
    }
}
