import java.util.Scanner;

public class ConversoTempo {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int segundos_totais, resto;

        System.out.print("Digite o total de segundos: ");
        segundos_totais = leitor.nextInt();

        int horas = segundos_totais / 3600;
        resto = segundos_totais % 3600;

        int minutos = resto / 60;
        int segundos_finais = resto % 60;

        System.out.printf("%dh, %dmin e %dseg%n", horas, minutos, segundos_finais);

        leitor.close();
    }
}
