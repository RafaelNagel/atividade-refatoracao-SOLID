package desconto;

public class DescontoFuncionario implements PoliticaDesconto {

    @Override
    public double aplicarDesconto(double valor) {
        return valor * 0.50;
    }
}
