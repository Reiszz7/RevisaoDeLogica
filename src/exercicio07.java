import java.util.Scanner;

public class exercicio07 {

    public static boolean verificarSenha(String senhaDigitada, String senhaCorreta) {
        return senhaDigitada.equals(senhaCorreta);
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String usuarioCorreto = "admin";
        String senhaCorreta = "4321";
        int maximoTentativas = 3;
        boolean acessoLiberado = false;

        System.out.print("Digite o usuário: ");
        String usuario = scanner.nextLine();

        if (!usuario.equals(usuarioCorreto)) {
            System.out.println("Usuário não encontrado.");
        } else {
            for (int tentativa = 1; tentativa <= maximoTentativas; tentativa++) {
                System.out.print("Tentativa " + tentativa + " - Digite a senha: ");
                String senhaDigitada = scanner.nextLine();

                if (verificarSenha(senhaDigitada, senhaCorreta)) {
                    acessoLiberado = true;
                    break;
                } else {
                    int restantes = maximoTentativas - tentativa;
                    if (restantes > 0) {
                        System.out.println("Senha incorreta. Tentativas restantes: " + restantes);
                    }
                }
            }

            if (acessoLiberado) {
                System.out.println("Acesso liberado! Bem-vindo(a)!");
            } else {
                System.out.println("Acesso bloqueado! Entre em contato com o suporte.");
            }
        }

        scanner.close();
    }
}
