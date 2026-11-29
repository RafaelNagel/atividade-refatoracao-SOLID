package model;

import java.util.ArrayList;
import java.util.List;

public class Pedido {

    private final String tipoCliente;
    private final String emailCliente;
    private final List<Double> itens;
    private double valorFinal;

    public Pedido(String tipoCliente, String emailCliente) {
        this.tipoCliente = tipoCliente;
        this.emailCliente = emailCliente;
        this.itens = new ArrayList<>();
    }

    public void adicionarItem(double preco) {
        itens.add(preco);
    }

    public double calcularTotal() {
        return itens.stream()
                .mapToDouble(Double::doubleValue)
                .sum() + calcularFrete();
    }

    protected double calcularFrete() {
        return 25.00;
    }

    public String getTipoCliente() {
        return tipoCliente;
    }

    public String getEmailCliente() {
        return emailCliente;
    }

    public List<Double> getItens() {
        return itens;
    }

    public void setValorFinal(double valorFinal) {
        this.valorFinal = valorFinal;
    }
}
