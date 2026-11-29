package desconto;

public class DescontoComum implements PoliticaDesconto {

    @Override
    public double aplicarDesconto(double valor) {
        return valor * 0.95;
    }
}
