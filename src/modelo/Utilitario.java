package modelo;

import enums.SituacaoVeiculo;
import excecoes.ValidacaoException;

public class Utilitario extends Veiculo {
    private double capacidadeCarga;
    private double volumeArmazenamento;

    public Utilitario(int id, String placa, String marca, String modelo,
                      int ano, double quilometragem, double valorDiaria,
                      SituacaoVeiculo situacao, double capacidadeCarga,
                      double volumeArmazenamento) {
        super(id, placa, marca, modelo, ano, quilometragem, valorDiaria, situacao);
        if (capacidadeCarga <= 0 || volumeArmazenamento <= 0) {
            throw new ValidacaoException("Carga e volume devem ser maiores que zero.");
        }
        this.capacidadeCarga = capacidadeCarga;
        this.volumeArmazenamento = volumeArmazenamento;
    }

    // Acréscimo de 15%
    @Override
    public double calcularValorLocacao(double diariaContratada, int dias) {
        return diariaContratada * diasCobrados(dias) * 1.15;
    }

    public double getCapacidadeCarga() { return capacidadeCarga; }
    public double getVolumeArmazenamento() { return volumeArmazenamento; }

    @Override
    public String exibirInformacoes() {
        return "Utilitário " + super.exibirInformacoes()
                + " | carga " + capacidadeCarga + " kg | volume "
                + volumeArmazenamento + " m³";
    }
}