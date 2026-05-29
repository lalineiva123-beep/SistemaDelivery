import java.util.Scanner;

public class PrincipalDelivery {
    public static void main(String[] args) {
        Produto cheese = new Produto("Combo Cheese Burguer", 34.90);
        Produto bacon = new Produto("Combo X-Bacon", 39.90);
        Produto salada = new Produto("Combo X-Salada", 35.90);
        Produto tudo = new Produto("Combo X-Tudo", 49.90);

        Scanner sc = new Scanner(System.in);
        int escolha = 0;
        double total = 0;

        while (escolha != 5) {
            System.out.println("\n--- BEM-VINDO AO SISTEMA DE DELIVERY ---");
            System.out.println("Escolha o seu pedido:");
            System.out.println("1 - Combo Cheese Burguer (R$ 34,90)\n2 - Combo X-Bacon (R$ 39,90)\n3 - Combo X-Salada (R$ 35,90)\n4 - Combo X-Tudo (R$ 49,90)\n5 - Sair");
            escolha = sc.nextInt();

            Pedido pedidoSelecionado = null;

            if (escolha == 1) {
                pedidoSelecionado = new Pedido(cheese);
                total += 34.90;
            } else if (escolha == 2) {
                pedidoSelecionado = new Pedido(bacon);
                total += 39.90;
            } else if (escolha == 3) {
                pedidoSelecionado = new Pedido(salada);
                total += 35.90;
            } else if (escolha == 4) {
                pedidoSelecionado = new Pedido(tudo);
                total += 49.90;
            } else if (escolha == 5) {
                System.out.println("Saindo do Sistema Delivery...\nVocê saiu do programa.");
            }
            else if (escolha != 5) {
                System.out.println("Opção inválida, tente novamente.");
            } if (pedidoSelecionado != null) {
                pedidoSelecionado.mostrarPedido();
                System.out.println("Total do pedido atual: R$ " + total);
            }
        }
        sc.close();
    }
}