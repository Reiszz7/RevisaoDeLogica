package exercicio11;

import java.util.Scanner;

public class MenuTemperatura {

    private Scanner scanner;
    private ConversorTemperatura conversor;

    public MenuTemperatura(Scanner scanner, ConversorTemperatura conversor) {
        this.scanner = scanner;
        this.conversor = conversor;
    }

    public void exibirMenu() {
        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║     CONVERSOR DE TEMPERATURAS        ║");
        System.out.println("╠══════════════════════════════════════╣");
        System.out.println("║  1 - Celsius    → Fahrenheit         ║");
        System.out.println("║  2 - Celsius    → Kelvin             ║");
        System.out.println("║  3 - Fahrenheit → Celsius            ║");
        System.out.println("║  4 - Fahrenheit → Kelvin             ║");
        System.out.println("║  5 - Kelvin     → Celsius            ║");
        System.out.println("║  6 - Kelvin     → Fahrenheit         ║");
        System.out.println("║  7 - Sair                            ║");
        System.out.println("╚══════════════════════════════════════╝");
        System.out.print("  Opção: ");
    }

    public void executarOpcao(int opcao) {
        if (opcao == 7) return;

        System.out.print("  Digite a temperatura: ");
        double temp = scanner.nextDouble();

        if ((opcao == 5 || opcao == 6) && temp < 0) {
            System.out.println("  Erro: valores em Kelvin não podem ser negativos.");
            return;
        }

        String resultado = "";

        switch (opcao) {
            case 1: resultado = String.format("%.2f°C = %.2f°F", temp, conversor.celsiusParaFahrenheit(temp)); break;
            case 2: resultado = String.format("%.2f°C = %.2fK",  temp, conversor.celsiusParaKelvin(temp));     break;
            case 3: resultado = String.format("%.2f°F = %.2f°C", temp, conversor.fahrenheitParaCelsius(temp)); break;
            case 4: resultado = String.format("%.2f°F = %.2fK",  temp, conversor.fahrenheitParaKelvin(temp));  break;
            case 5: resultado = String.format("%.2fK = %.2f°C",  temp, conversor.kelvinParaCelsius(temp));     break;
            case 6: resultado = String.format("%.2fK = %.2f°F",  temp, conversor.kelvinParaFahrenheit(temp));  break;
            default: System.out.println("  Opção inválida!"); return;
        }

        System.out.println("  ──────────────────────────────────────");
        System.out.println("  Resultado: " + resultado);
        System.out.println("  ──────────────────────────────────────");
    }
}
