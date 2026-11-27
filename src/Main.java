
public class Main {

    public static void main(String[] args) {

        int[] vetor = new int[1000];

        System.out.println("===== VETOR - ORDEM DE GERACAO =====");

        for (int i = 0; i < vetor.length; i++) {

            vetor[i] = (int) (Math.random() * 19999) - 9999;

            System.out.print(vetor[i] + " ");

            if ((i + 1) % 20 == 0) {
                System.out.println();
            }
        }

        ListaDuplamenteEncadeada lista = new ListaDuplamenteEncadeada();

        for (int i = 0; i < vetor.length; i++) {
            lista.inserirOrdenado(vetor[i]);
        }

        System.out.println("\n\n===== LISTA EM ORDEM CRESCENTE =====");
        lista.imprimirCrescente();

        System.out.println("\n===== LISTA EM ORDEM DECRESCENTE =====");
        lista.imprimirDecrescente();

        lista.removerPrimos();

        System.out.println("\n===== LISTA APOS REMOVER OS PRIMOS =====");
        lista.imprimirCrescente();
    }
}
