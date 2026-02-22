public class VerificarUnicos {

    public static int verificarUnicos(int[] vetor, int tamanho) {
        for (int i = 0; i < tamanho; i++) {
            for (int j = i + 1; j < tamanho; j++) {
                if (vetor[i] == vetor[j]) {
                    return 0;
                }
            }
        }
        return 1;
    }

    public static void main(String[] args) {
        int[] numeros = {10, 5, 8, 3, 8, 2, 9, 1};
        int tam = 8;

        if (verificarUnicos(numeros, tam) == 1) {
            System.out.println("Valida");
        } else {
            System.out.println("Invalida");
        }
    }
}
