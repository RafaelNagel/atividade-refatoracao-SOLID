package pagamento;

public class PagamentoPix implements PagamentoPixImpl {

    @Override
    public void gerarQrCodePix() {
        System.out.println("QR Code PIX gerado com sucesso!");
    }
}
