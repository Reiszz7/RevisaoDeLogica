package exercicio09;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o início do intervalo: ");
        int inicio = scanner.nextInt();

        System.out.print("Digite o fim do intervalo: ");
        int fim = scanner.nextInt();

        if (inicio > fim) {
            System.out.println("Erro: o início deve ser menor que o fim.");
        } else {
            VerificadorPrimo verificador = new VerificadorPrimo(inicio, fim);
            ExibidorPrimo exibidor = new ExibidorPrimo(verificador);
            exibidor.exibirPrimos();
        }

        scanner.close();
    }
}
