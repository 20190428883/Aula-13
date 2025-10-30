class Ref {
    int valor;
    Ref anterior;
    Ref proximo;

    Ref(int valor) {
        this.valor = valor;
        this.anterior = null;
        this.proximo = null;
    }
}

class ListaDuplamenteLigada {
    Ref inicio;
    Ref fim;

    void inserirNaOrdem(int valor) {
        Ref novo = new Ref(valor);

        if (inicio == null) { 
            inicio = fim = novo;
            return;
        }

        if (valor <= inicio.valor) { 
            novo.proximo = inicio;
            inicio.anterior = novo;
            inicio = novo;
            return;
        }

        if (valor >= fim.valor) { 
            fim.proximo = novo;
            novo.anterior = fim;
            fim = novo;
            return;
        }

        Ref atual = inicio;
        while (atual != null && atual.valor < valor) {
            atual = atual.proximo;
        }

        novo.proximo = atual;
        novo.anterior = atual.anterior;
        atual.anterior.proximo = novo;
        atual.anterior = novo;
    }

    void imprimirCrescendo() {
        Ref atual = inicio;
        System.out.print("[");
        while (atual != null) {
            System.out.print(atual.valor);
            if (atual.proximo != null) 
                System.out.print(" | ");
            atual = atual.proximo;
        }
        System.out.println("]");
    }

    void imprimirDecrescendo() {
        Ref atual = fim;
        System.out.print("[");
        while (atual != null) {
            System.out.print(atual.valor);
            if (atual.anterior != null) 
                System.out.print(" | ");
            atual = atual.anterior;
        }
        System.out.println("]");
    }

    void removerPrimos() {
        Ref atual = inicio;
        while (atual != null) {
            Ref proximo = atual.proximo;
            if (ehPrimo(Math.abs(atual.valor))) {
                removerRef(atual);
            }
            atual = proximo;
        }
    }

    void removerRef(Ref no) {
        if (no.anterior != null) 
            no.anterior.proximo = no.proximo;
        else 
            inicio = no.proximo;

        if (no.proximo != null) 
            no.proximo.anterior = no.anterior;
        else 
            fim = no.anterior;
    }

    boolean ehPrimo(int n) {
        if (n < 2) 
            return false;
        if (n == 2) 
            return true;
        if (n % 2 == 0) 
            return false;
        for (int i = 3; i * i <= n; i += 2) {
            if (n % i == 0) 
                return false;
        }
        return true;
    }
}

public class CriandoCodigo {

    static int comeco = 12345;

    static int gerarNumero() {
        comeco = (1103515245 * comeco + 12345) & 0x7fffffff;
        return comeco;
    }

    static int gerarEntre(int min, int max) {
        int valor = gerarNumero();
        return min + (valor % (max - min + 1));
    }

    public static void main(String[] args) {
        int[] vetor = new int[1000];
        ListaDuplamenteLigada lista = new ListaDuplamenteLigada();

        for (int i = 0; i < 1000; i++) {
            vetor[i] = gerarEntre(-9999, 9999);
        }

        System.out.println("Vetor gerado: \n");
        System.out.print("[");
        for (int i = 0; i < 1000; i++) {
            System.out.print(vetor[i]);
            if (i < 999) System.out.print(" | ");
        }
        
        System.out.println("]");

        for (int i = 0; i < 1000; i++) {
            lista.inserirNaOrdem(vetor[i]);
        }

        System.out.println("\nLista em ordem crescente: \n");
        lista.imprimirCrescendo();

        System.out.println("\nLista em ordem decrescente: \n");
        lista.imprimirDecrescendo();

        lista.removerPrimos();
        System.out.println("\nLista após remover primos: \n");
        lista.imprimirCrescendo();
    }

}
