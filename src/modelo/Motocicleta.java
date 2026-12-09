package modelo;

import enums.SituacaoVeiculo;
import excecoes.ValidacaoException;

public class Motocicleta extends Veiculo {
    private int cilindradas;
    private String tipoPartida;

    public Motocicleta(int id, String placa, String marca, String modelo,
                       int ano, double quilometragem, double valorDiaria,
                       SituacaoVeiculo situacao, int cilindradas,
                       String tipoPartida) {
        super(id, placa, marca, modelo, ano, quilometragem, valorDiaria, situacao);
        if (cilindradas <= 0) {
            throw new ValidacaoException("As cilindradas devem ser maiores que zero.");
        }
        this.cilindradas = cilindradas;
        this.tipoPartida = Pessoa.exigirTexto(tipoPartida, "tipo de partida");
    }

    // Desconto de 10%
    @Override
    public double calcularValorLocacao(double diariaContratada, int dias) {
        return diariaContratada * diasCobrados(dias) * 0.90;
    }

    public int getCilindradas() { return cilindradas; }
    public String getTipoPartida() { return tipoPartida; }

    @Override
    public String exibirInformacoes() {
        return "Motocicleta " + super.exibirInformacoes()
                + " | " + cilindradas + "cc | partida " + tipoPartida;
    }
}