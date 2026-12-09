package modelo;

import enums.SituacaoVeiculo;
import excecoes.ValidacaoException;
import interfaces.Locavel;

public abstract class Veiculo implements Locavel {
    private int id;
    private String placa;
    private String marca;
    private String modelo;
    private int ano;
    private double quilometragem;
    private double valorDiaria;
    private SituacaoVeiculo situacao;

    public Veiculo(int id, String placa, String marca, String modelo,
                   int ano, double quilometragem, double valorDiaria,
                   SituacaoVeiculo situacao) {
        if (id <= 0) {
            throw new ValidacaoException("ID inválido.");
        }
        if (ano < 1900) {
            throw new ValidacaoException("Ano inválido.");
        }
        if (quilometragem < 0) {
            throw new ValidacaoException("A quilometragem não pode ser negativa.");
        }
        if (valorDiaria < 0) {
            throw new ValidacaoException("O valor da diária não pode ser negativo.");
        }
        this.id = id;
        this.placa = Pessoa.exigirTexto(placa, "placa");
        this.marca = Pessoa.exigirTexto(marca, "marca");
        this.modelo = Pessoa.exigirTexto(modelo, "modelo");
        this.ano = ano;
        this.quilometragem = quilometragem;
        this.valorDiaria = valorDiaria;
        this.situacao = situacao;
    }

    // Cada categoria define sua própria regra (polimorfismo).
    // Recebe a diária como parâmetro para a locação poder usar a
    // tarifa contratada, e não a atual (RN08).
    public abstract double calcularValorLocacao(double diariaContratada, int dias);

    public double calcularValorLocacao(int dias) {
        return calcularValorLocacao(valorDiaria, dias);
    }

    // Período mínimo de uma diária (RN03)
    protected int diasCobrados(int dias) {
        return Math.max(dias, 1);
    }

    @Override
    public boolean estaDisponivel() {
        return situacao == SituacaoVeiculo.DISPONIVEL;
    }

    @Override
    public void locar() {
        if (!estaDisponivel()) {
            throw new ValidacaoException("O veículo " + placa + " não está disponível para locação.");
        }
        situacao = SituacaoVeiculo.LOCADO;
    }

    @Override
    public void devolver() {
        if (situacao != SituacaoVeiculo.LOCADO) {
            throw new ValidacaoException("O veículo " + placa + " não está locado.");
        }
        situacao = SituacaoVeiculo.DISPONIVEL;
    }

    public void alterarSituacao(SituacaoVeiculo novaSituacao) {
        this.situacao = novaSituacao;
    }

    public void atualizarQuilometragem(double novaQuilometragem) {
        if (novaQuilometragem < quilometragem) {
            throw new ValidacaoException("A nova quilometragem não pode ser menor que a atual.");
        }
        this.quilometragem = novaQuilometragem;
    }

    public void setValorDiaria(double valorDiaria) {
        if (valorDiaria < 0) {
            throw new ValidacaoException("O valor da diária não pode ser negativo.");
        }
        this.valorDiaria = valorDiaria;
    }

    public String exibirInformacoes() {
        return "[" + id + "] " + placa + " | " + marca + " " + modelo + " (" + ano + ")"
                + " | " + quilometragem + " km"
                + " | Diária: R$ " + String.format("%.2f", valorDiaria)
                + " | " + situacao;
    }

    public int getId() { return id; }
    public String getPlaca() { return placa; }
    public String getMarca() { return marca; }
    public String getModelo() { return modelo; }
    public int getAno() { return ano; }
    public double getQuilometragem() { return quilometragem; }
    public double getValorDiaria() { return valorDiaria; }
    public SituacaoVeiculo getSituacao() { return situacao; }

    @Override
    public String toString() {
        return exibirInformacoes();
    }
}