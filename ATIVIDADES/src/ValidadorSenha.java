import java.util.Scanner;

public class ValidadorSenha {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        String senha;
        int especial = 0;
        int tamanho;

        System.out.print("Senha: ");
        senha = leitor.next();

        tamanho = senha.length();

        for (int i = 0; i < senha.length(); i++) {
            char c = senha.charAt(i);
            if (c == '@' || c == '#' || c == '$' || c == '%' || c == '&' || c == '*') {
                especial = 1;
            }
        }

        if (tamanho >= 8 && especial == 1) {
            System.out.println("Valida!");
        } else {
            System.out.println("Invalida!");
            if (tamanho < 8) {
                System.out.println("MOTIVO: senha deve conter pelo menos 8 caracteres");
            }
            if (especial == 0) {
                System.out.println("MOTIVO: senha deve conter pelo menos um caractere especial");
            }
        }

        leitor.close();
    }
}