public class PilhaDinamica {
    private No topo;

    public PilhaDinamica() {
        topo = null;
    }

    public boolean isVazia() {
        return topo == null;
    }

    public boolean push(int valor) {
        No novo = new No(valor);

        novo.prox = topo;
        topo = novo;
        return true;
    }

    public Integer pop() {
        if (isVazia()) {
            System.out.println("Pilha vazia");
            return null;
        }

        int valor = topo.valor;
        topo = topo.prox;
        return valor;
    }

    public Integer peek() {
        if (isVazia()) {
            System.out.println("Pilha vazia");
            return null;
        }

        return topo.valor;
    }

    public void exibir() {
        if (isVazia()) {
            System.out.println("Pilha vazia");
            return;
        }

        No aux = topo;
        while (aux != null) {
            System.out.println(aux.valor);
            aux = aux.prox;
        }
    }
}