package model;

public class PedidoDigital extends Pedido{

    public PedidoDigital(String tipoCliente, String emailCliente) {
        super(tipoCliente, emailCliente);
    }

    @Override
    protected double calcularFrete() {
        return 0.0;
    }
}
