package ui;

import enums.SituacaoVeiculo;
import modelo.*;

public class Main {
    public static void main(String[] args) {
        Veiculo[] frota = {
            new Automovel(1, "ABC-1234", "Fiat", "Argo", 2022, 15000, 100.0,
                          SituacaoVeiculo.DISPONIVEL, 4, 5, "Manual"),
            new Motocicleta(2, "DEF-5678", "Honda", "CG 160", 2023, 5000, 100.0,
                            SituacaoVeiculo.DISPONIVEL, 160, "Elétrica"),
            new Utilitario(3, "GHI-9012", "Fiat", "Fiorino", 2021, 40000, 100.0,
                           SituacaoVeiculo.DISPONIVEL, 650, 3.0)
        };

        for (Veiculo v : frota) {
            System.out.println(v.exibirInformacoes());
            System.out.println("3 diárias: R$ " + v.calcularValorLocacao(3));
        }
    }
}