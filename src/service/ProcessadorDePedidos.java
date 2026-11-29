package service;

import desconto.PoliticaDesconto;
import model.Pedido;
import notification.ServicoNotificacao;
import repository.RepositorioPedido;

public class ProcessadorDePedidos {

    private final RepositorioPedido repositorio;
    private final ServicoNotificacao notificacao;
    private final PoliticaDesconto politicaDesconto;

    public ProcessadorDePedidos(RepositorioPedido repositorio,
                                ServicoNotificacao notificacao,
                                PoliticaDesconto politicaDesconto) {
        this.repositorio = repositorio;
        this.notificacao = notificacao;
        this.politicaDesconto = politicaDesconto;
    }

    public void processar(Pedido pedido) {

        double valorTotal = pedido.calcularTotal();

        double valorFinal = politicaDesconto.aplicarDesconto(valorTotal);

        pedido.setValorFinal(valorFinal);

        repositorio.salvar(pedido);

        notificacao.enviarConfirmacao(
                pedido.getEmailCliente(),
                "Pedido confirmado no valor de R$ " + valorFinal
        );
    }
}
