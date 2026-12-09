package modelo;

import enums.FormaPagamento;
import enums.SituacaoPagamento;
import excecoes.ValidacaoException;
import java.time.LocalDate;

public class Pagamento {
    private int id;
    private double valor;
    private LocalDate data;
    private FormaPagamento forma;
    private SituacaoPagamento situacao;

    public Pagamento(int id, double valor, FormaPagamento forma) {
        if (id <= 0) {
            throw new ValidacaoException("ID de pagamento inválido.");
        }
        if (valor < 0) {
            throw new ValidacaoException("O valor do pagamento não pode ser negativo.");
        }
        if (forma == null) {
            throw new ValidacaoException("A forma de pagamento é obrigatória.");
        }
        this.id = id;
        this.valor = valor;
        this.forma = forma;
        this.situacao = SituacaoPagamento.PENDENTE;
    }

    public void confirmar(LocalDate data) {
        if (data == null) {
            throw new ValidacaoException("A data do pagamento é obrigatória.");
        }
        this.data = data;
        this.situacao = SituacaoPagamento.CONFIRMADO;
    }

    public int getId() { return id; }
    public double getValor() { return valor; }
    public LocalDate getData() { return data; }
    public FormaPagamento getForma() { return forma; }
    public SituacaoPagamento getSituacao() { return situacao; }

    @Override
    public String toString() {
        return "Pagamento [" + id + "] R$ " + String.format("%.2f", valor)
                + " | " + forma + " | " + situacao;
    }
}