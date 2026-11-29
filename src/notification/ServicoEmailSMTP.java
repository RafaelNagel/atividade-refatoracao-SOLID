package notification;

public class ServicoEmailSMTP implements ServicoNotificacao {

    @Override
    public void enviarConfirmacao(String destinario, String mensagem) {
        System.out.println(
                "Enviando e-mail SMTP para " + destinario + ": " + mensagem
        );
    }
}
