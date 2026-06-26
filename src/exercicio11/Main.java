package exercicio11;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ConversorTemperatura conversor = new ConversorTemperatura();
        MenuTemperatura menu = new MenuTemperatura(scanner, conversor);

        boolean continuar = true;

        while (continuar) {
            menu.exibirMenu();
            int opcao = scanner.nextInt();

            if (opcao == 7) {
                System.out.println("\n  Encerrando conversor. Até logo!");
                continuar = false;
            } else {
                menu.executarOpcao(opcao);
            }
        }

        scanner.close();
    }
}

