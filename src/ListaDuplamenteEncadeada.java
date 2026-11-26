
public class ListaDuplamenteEncadeada {

    private No inicio;
    private No fim;

    public ListaDuplamenteEncadeada() {
        this.inicio = null;
        this.fim = null;
    }

    public void inserirOrdenado(int valor) {

        No novo = new No(valor);

        if (inicio == null) {
            inicio = novo;
            fim = novo;
            return;
        }

        if (valor <= inicio.valor) {
            novo.proximo = inicio;
            inicio.anterior = novo;
            inicio = novo;
            return;
        }

        if (valor >= fim.valor) {
            novo.anterior = fim;
            fim.proximo = novo;
            fim = novo;
            return;
        }

        No atual = inicio;

        while (atual != null && atual.valor < valor) {
            atual = atual.proximo;
        }

        novo.proximo = atual;
        novo.anterior = atual.anterior;

        atual.anterior.proximo = novo;
        atual.anterior = novo;
    }

    public void imprimirCrescente() {

        No atual = inicio;

        while (atual != null) {
            System.out.print(atual.valor + " ");
            atual = atual.proximo;
        }

        System.out.println();
    }

    public void imprimirDecrescente() {

        No atual = fim;

        while (atual != null) {
            System.out.print(atual.valor + " ");
            atual = atual.anterior;
        }

        System.out.println();
    }

    private boolean ehPrimo(int numero) {

        if (numero <= 1) {
            return false;
        }

        for (int i = 2; i <= numero / i; i++) {
            if (numero % i == 0) {
                return false;
            }
        }

        return true;
    }

    public void removerPrimos() {

        No atual = inicio;

        while (atual != null) {

            No proximo = atual.proximo;

            if (ehPrimo(atual.valor)) {

                if (atual.anterior == null) {
                    inicio = atual.proximo;
                } else {
                    atual.anterior.proximo = atual.proximo;
                }

                if (atual.proximo == null) {
                    fim = atual.anterior;
                } else {
                    atual.proximo.anterior = atual.anterior;
                }
            }

            atual = proximo;
        }
    }
}
