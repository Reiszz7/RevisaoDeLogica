package exercicio09;

public class ExibidorPrimo {

    private VerificadorPrimo verificador;

    public ExibidorPrimo(VerificadorPrimo verificador) {
        this.verificador = verificador;
    }

    public void exibirPrimos() {
        int totalPrimos = 0;

        System.out.println("Números primos entre " + verificador.getInicio() + " e " + verificador.getFim() + ":");

        for (int i = verificador.getInicio(); i <= verificador.getFim(); i++) {
            if (verificador.ehPrimo(i)) {
                System.out.print(i + " ");
                totalPrimos++;
            }
        }

        System.out.println();
        System.out.println("Total de primos encontrados: " + totalPrimos);
    }
}
