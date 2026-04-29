// Nome: Samyr novaes de almeida vieira
// Matrícula: 1261934762

public class Exercicio04 {

    public static int contarPares(int[] array) {
        int contador = 0;

        for (int i = 0; i < array.length; i++) {
            if (array[i] % 2 == 0) {
                contador++;
            }
        }

        return contador;
    }

    public static void main(String[] args) {
        int[] numeros = {1, 2, 3, 4, 5, 6};

        int quantidadePares = contarPares(numeros);

        System.out.println("Quantidade de pares: " + quantidadePares);
    }
}