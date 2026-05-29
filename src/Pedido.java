import java.util.Scanner;

public class Pedido {
    private Produto produto;
    Scanner sc = new Scanner(System.in);

    public Pedido(Produto produto) {
        this.produto = produto;
    }

    public void mostrarPedido() {
        System.out.println("Qual bebida você deseja? (Coca-Cola, Guaraná, Sprite)");
        String bebida = sc.nextLine();
        System.out.println("Pedido realizado com sucesso!");
        System.out.println("Produto: " + produto.getNome());
        System.out.println("Bebida: " + bebida);
        System.out.println("Preço: R$ " + produto.getPreco());
        System.out.println("Seu pedido será enviado para o preparo.");
    }
}
