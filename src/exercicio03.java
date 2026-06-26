import java.util.Scanner;

public class exercicio03 {

    public static void exibirTabuada(int numero) {
        System.out.println("===== TABUADA DO " + numero + " =====");
        for (int i = 1; i <= 10; i++) {
            System.out.println(numero + " x " + i + " = " + (numero * i));
        }
        System.out.println("========================");
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite um número: ");
        int numero = scanner.nextInt();

        exibirTabuada(numero);

        scanner.close();
    }
}