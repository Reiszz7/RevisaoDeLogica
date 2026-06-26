package exercicio10;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Calculadora calculadora = new Calculadora();
        Menu menu = new Menu(scanner, calculadora);

        boolean continuar = true;

        while (continuar) {
            menu.exibirMenu();
            int opcao = scanner.nextInt();

            if (opcao == 5) {
                continuar = false;
                System.out.println("Encerrando... Até logo!");
            } else {
                menu.executarOperacao(opcao);
            }
        }

        scanner.close();
    }
}
