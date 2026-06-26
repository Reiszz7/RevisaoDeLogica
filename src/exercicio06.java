import java.util.Scanner;

public class exercicio06 {

    public static void exibirFibonacci(int n) {
        int anterior = 0;
        int atual = 1;

        System.out.print("Sequência de Fibonacci (" + n + " termos):\n");

        for (int i = 1; i <= n; i++) {
            System.out.print(anterior + " ");
            int proximo = anterior + atual;
            anterior = atual;
            atual = proximo;
        }

        System.out.println();
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite quantos termos deseja exibir: ");
        int n = scanner.nextInt();

        if (n <= 0) {
            System.out.println("Erro: digite um número maior que zero");
        } else {
            exibirFibonacci(n);
        }

        scanner.close();
    }
}