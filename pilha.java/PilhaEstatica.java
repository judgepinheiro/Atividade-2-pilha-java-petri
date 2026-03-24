public class PilhaEstatica {
    private int[] dados;
    private int topo;

    public PilhaEstatica(int capacidade) {
        dados = new int[capacidade];
        topo = -1;
    }

    public boolean isVazia() {
        return topo == -1;
    }

    public boolean isCheia() {
        return topo == dados.length - 1;
    }

    public boolean push(int valor) {
        if (isCheia()) {
            System.out.println("Pilha cheia");
            return false;
        }
        topo++;
        dados[topo] = valor;
        return true;
    }

    public Integer pop() {
        if (isVazia()) {
            System.out.println("Pilha vazia");
            return null;
        }
        int valor = dados[topo];
        topo--;
        return valor;
    }

    public Integer peek() {
        if (isVazia()) {
            System.out.println("Pilha vazia");
            return null;
        }
        return dados[topo];
    }

    public void exibir() {
        if (isVazia()) {
            System.out.println("Pilha vazia");
            return;
        }

        for (int i = topo; i >= 0; i--) {
            System.out.println(dados[i]);
        }
    }
}