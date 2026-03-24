import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        PilhaEstatica pe = new PilhaEstatica(5);
        PilhaDinamica pd = new PilhaDinamica();

        int op, tipo, valor;

        do {
            System.out.println("\n1-Push 2-Pop 3-Peek 4-Exibir 5-Sair");
            op = sc.nextInt();

            if (op != 0) {
                System.out.println("1-Estatica 2-Dinamica:");
                tipo = sc.nextInt();
            } else {
                tipo = 0;
            }

            switch (op) {
                case 1:
                    System.out.print("Valor: ");
                    valor = sc.nextInt();
                    if (tipo == 1) pe.push(valor);
                    else pd.push(valor);
                    break;

                case 2:
                    if (tipo == 1)
                        System.out.println("Retirando: " + pe.pop());
                    else
                        System.out.println("Retirando: " + pd.pop());
                    break;

                case 3:
                    if (tipo == 1)
                        System.out.println("Topo: " + pe.peek());
                    else
                        System.out.println("Topo: " + pd.peek());
                    break;

                case 4:
                    if (tipo == 1) pe.exibir();
                    else pd.exibir();
                    break;

                case 0:
                    System.out.println("Fim");
                    break;

                default:
                    System.out.println("Invalido");
            }

        } while (op != 0);

        sc.close();
    }
}