import java.util.Scanner;

public class exercicio05 {

    public static long calcularFatorial(int numero) {
        long resultado = 1;
        for (int i = 2; i <= numero; i++) {
            resultado *= i;
        }
        return resultado;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite um número inteiro: ");
        int numero = scanner.nextInt();

        if (numero < 0) {
            System.out.println("Erro: fatorial não definido para negativos");
        } else {
            long resultado = calcularFatorial(numero);
            System.out.println(numero + "! = " + resultado);
        }

        scanner.close();
    }
}