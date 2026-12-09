package modelo;

import enums.SituacaoVeiculo;
import excecoes.ValidacaoException;

public class Automovel extends Veiculo {
    private int quantidadePortas;
    private int quantidadePassageiros;
    private String tipoCambio;

    public Automovel(int id, String placa, String marca, String modelo,
                     int ano, double quilometragem, double valorDiaria,
                     SituacaoVeiculo situacao, int quantidadePortas,
                     int quantidadePassageiros, String tipoCambio) {
        super(id, placa, marca, modelo, ano, quilometragem, valorDiaria, situacao);
        if (quantidadePortas <= 0 || quantidadePassageiros <= 0) {
            throw new ValidacaoException("Portas e passageiros devem ser maiores que zero.");
        }
        this.quantidadePortas = quantidadePortas;
        this.quantidadePassageiros = quantidadePassageiros;
        this.tipoCambio = Pessoa.exigirTexto(tipoCambio, "tipo de câmbio");
    }

    @Override
    public double calcularValorLocacao(double diariaContratada, int dias) {
        return diariaContratada * diasCobrados(dias);
    }

    public int getQuantidadePortas() { return quantidadePortas; }
    public int getQuantidadePassageiros() { return quantidadePassageiros; }
    public String getTipoCambio() { return tipoCambio; }

    @Override
    public String exibirInformacoes() {
        return "Automóvel " + super.exibirInformacoes()
                + " | " + quantidadePortas + " portas | "
                + quantidadePassageiros + " passageiros | câmbio " + tipoCambio;
    }
}