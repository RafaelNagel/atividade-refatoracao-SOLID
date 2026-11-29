package desconto;

public class DescontoVip implements PoliticaDesconto {

    @Override
    public double aplicarDesconto(double valor) {
        return valor * 0.80;
    }
}
