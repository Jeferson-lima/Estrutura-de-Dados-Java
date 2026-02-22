import java.util.Scanner;

public class CalculadoraNotas {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        int notas, resto;

        notas = leitor.nextInt();

        resto = notas;

        int valor_50 = resto / 50;
        System.out.printf("%d nota(s) de R$ 50,00 \n", valor_50);
        resto = resto % 50;

        int valor_20 = resto / 20;
        System.out.printf("%d nota(s) de R$ 20,00 %n", valor_20);
        resto = resto % 20;

        int valor_10 = resto / 10;
        System.out.printf("%d nota(s) de R$ 10,00 %n", valor_10);
        resto = resto % 10;

        leitor.close();
    }
}
