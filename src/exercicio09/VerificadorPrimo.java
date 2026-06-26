package exercicio09;

public class VerificadorPrimo {

    private int inicio;
    private int fim;

    public VerificadorPrimo(int inicio, int fim) {
        this.inicio = inicio;
        this.fim = fim;
    }

    public boolean ehPrimo(int numero) {
        if (numero <= 1) return false;

        for (int i = 2; i <= Math.sqrt(numero); i++) {
            if (numero % i == 0) return false;
        }
        return true;
    }

    public int getInicio() { return inicio; }
    public int getFim() { return fim; }
}
