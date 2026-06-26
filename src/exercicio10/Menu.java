package exercicio10;

import java.util.Scanner;

public class Menu {

    private Scanner scanner;
    private Calculadora calculadora;

    public Menu(Scanner scanner, Calculadora calculadora) {
        this.scanner = scanner;
        this.calculadora = calculadora;
    }

    public void exibirMenu() {
        System.out.println("\n=== MENU ===");
        System.out.println("1 - Soma");
        System.out.println("2 - Subtração");
        System.out.println("3 - Multiplicação");
        System.out.println("4 - Divisão");
        System.out.println("5 - Sair");
        System.out.print("Opção: ");
    }

    public void executarOperacao(int opcao) {
        if (opcao == 5) return;

        System.out.print("Operando 1: ");
        double a = scanner.nextDouble();
        System.out.print("Operando 2: ");
        double b = scanner.nextDouble();

        switch (opcao) {
            case 1:
                System.out.printf("Resultado: %.2f + %.2f = %.2f%n", a, b, calculadora.somar(a, b));
                break;
            case 2:
                System.out.printf("Resultado: %.2f - %.2f = %.2f%n", a, b, calculadora.subtrair(a, b));
                break;
            case 3:
                System.out.printf("Resultado: %.2f x %.2f = %.2f%n", a, b, calculadora.multiplicar(a, b));
                break;
            case 4:
                try {
                    System.out.printf("Resultado: %.2f / %.2f = %.2f%n", a, b, calculadora.dividir(a, b));
                } catch (ArithmeticException e) {
                    System.out.println(e.getMessage());
                }
                break;
            default:
                System.out.println("Opção inválida.");
        }
    }
}
