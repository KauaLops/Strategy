import concrete.BoletoStrategy;
import concrete.CartaoCreditoStrategy;
import concrete.PixStrategy;
import domain.Pedido;

public class Main {
    public static void main(String[] args) {
        double valorPedido = 200.0;


        Pedido pedidoCartao = new Pedido(valorPedido, new CartaoCreditoStrategy());
        System.out.printf("Pagamento com Cartão: R$ %.1f%n", pedidoCartao.calcularTotal());


        Pedido pedidoPix = new Pedido(valorPedido, new PixStrategy());
        System.out.printf("Pagamento com Pix: R$ %.1f%n", pedidoPix.calcularTotal());


        Pedido pedidoBoleto = new Pedido(valorPedido, new BoletoStrategy());
        System.out.printf("Pagamento com Boleto: R$ %.1f%n", pedidoBoleto.calcularTotal());


        System.out.println("\nAlterando forma de pagamento...");
        Pedido pedidoFlexivel = new Pedido(valorPedido, new CartaoCreditoStrategy());
        System.out.printf("Total com Cartão: R$ %.1f%n", pedidoFlexivel.calcularTotal());

        pedidoFlexivel.alterarEstrategia(new PixStrategy());
        System.out.printf("Novo total com Pix: R$ %.1f%n", pedidoFlexivel.calcularTotal());
    }
}