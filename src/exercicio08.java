import java.util.Scanner;

public class exercicio08 {

    public static long calcularPotencia(int base, int expoente) {
        if (expoente == 0) {
            return 1;
        }

        long resultado = 1;
        for (int i = 1; i <= expoente; i++) {
            resultado *= base;
        }
        return resultado;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite a base: ");
        int base = scanner.nextInt();

        System.out.print("Digite o expoente: ");
        int expoente = scanner.nextInt();

        long resultado = calcularPotencia(base, expoente);

        System.out.println(base + "^" + expoente + " = " + resultado);

        scanner.close();
    }
}
