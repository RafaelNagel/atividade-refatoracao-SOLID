package pagamento;

public interface PagamentoCartao {

    void processarCartaoCredito(String numeroCartao, int parcelas);
}
