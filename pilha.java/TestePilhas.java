public class TestePilhas {
    public static void main(String[] args) {

        System.out.println("=== TESTE DA PILHA DINAMICA ===");
        PilhaDinamica pd = new PilhaDinamica();

        pd.push(1);
        pd.push(2);
        pd.push(3);

        pd.exibir();

        System.out.println("Removido: " + pd.pop());
        System.out.println("Topo: " + pd.peek());

        System.out.println("\n=== TESTE DA PILHA ESTATICA ===");
        PilhaEstatica pe = new PilhaEstatica(3);

        pe.push(10);
        pe.push(20);
        pe.push(30);
        pe.push(40);

        pe.exibir();

        System.out.println("Removido: " + pe.pop());
        System.out.println("Topo: " + pe.peek());
    }
}
