public class ProcessaNotas {
    public static void main(String[] args) {
        float[] notas = {7.5f, 4.0f, 9.2f, 5.5f, 8.0f, 6.5f, 3.2f, 10.0f, 7.0f, 5.8f};
        int tamanho = 10, acimadamedia = 0;
        float soma = 0;


        for (int i = 0; i < tamanho; i++) {
            soma = soma + notas[i];
        }
        float media = soma / tamanho;

        float maior = notas[0];
        for (int i = 0; i < tamanho; i++) {
            if (notas[i] > maior) {
                maior = notas[i];
            }
            if (notas[i] > media) {
                acimadamedia++;
            }
        }


        System.out.printf("MEDIA: %.2f%n", media);
        System.out.println("Acima da media: " + acimadamedia);
        System.out.printf("Maior nota: %.2f%n", maior);
    }
}