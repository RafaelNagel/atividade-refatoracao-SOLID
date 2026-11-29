import desconto.DescontoComum;
import desconto.DescontoVip;
import desconto.PoliticaDesconto;
import model.Pedido;
import model.PedidoDigital;
import notification.ServicoEmailSMTP;
import notification.ServicoNotificacao;
import repository.BancoDeDadosMySQL;
import repository.RepositorioPedido;
import service.ProcessadorDePedidos;

public class SistemaPedidos {

    public static void main(String[] args) {

        RepositorioPedido repositorio = new BancoDeDadosMySQL();

        ServicoNotificacao notificacao = new ServicoEmailSMTP();

        PoliticaDesconto descontoVIP = new DescontoVip();

        ProcessadorDePedidos processador = new ProcessadorDePedidos(
                repositorio,
                notificacao,
                descontoVIP
        );

        Pedido pedido1 = new Pedido("VIP", "ana@email.com");
        pedido1.adicionarItem(100.0);

        processador.processar(pedido1);

        PoliticaDesconto descontoComum = new DescontoComum();

        ProcessadorDePedidos processadorComum = new ProcessadorDePedidos(
                repositorio,
                notificacao,
                descontoComum
        );

        Pedido pedido2 = new PedidoDigital("COMUM", "carlos@email.com");
        pedido2.adicionarItem(50.0);

        processadorComum.processar(pedido2);
    }
}
