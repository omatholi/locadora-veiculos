package ui;

import enums.*;
import modelo.*;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Endereco end = new Endereco("Rua das Flores", "10", "Centro",
                "São Luís", "MA", "65000-000");
        ClientePessoaFisica cliente = new ClientePessoaFisica(1, "Maria Silva",
                "98999990000", "maria@email.com", end, LocalDate.of(2026, 11, 1),
                SituacaoCadastral.ATIVO, "123.456.789-00", "12345678900",
                LocalDate.of(1995, 5, 20));
        Funcionario func = new Funcionario(1, "João Souza", "98988880000",
                "joao@locadora.com", end, "F001", "Atendente", 2500.0,
                SituacaoCadastral.ATIVO);
        Motocicleta moto = new Motocicleta(1, "DEF-5678", "Honda", "CG 160",
                2023, 5000, 100.0, SituacaoVeiculo.DISPONIVEL, 160, "Elétrica");

        Vistoria retirada = new Vistoria(TipoVistoria.RETIRADA, LocalDate.of(2026, 12, 1), 100);
        retirada.adicionarItem("Pneus", AvaliacaoItem.BOM);
        retirada.adicionarItem("Freios", AvaliacaoItem.BOM);

        Locacao locacao = new Locacao(1, cliente, func, moto,
                LocalDate.of(2026, 12, 1), LocalDate.of(2026, 12, 4), 5000, retirada);
        System.out.println(locacao);
        System.out.println("Valor previsto: R$ " + locacao.getValorPrevisto());
        System.out.println("Situação da moto: " + moto.getSituacao());

        Vistoria devolucao = new Vistoria(TipoVistoria.DEVOLUCAO, LocalDate.of(2026, 12, 6), 60);
        devolucao.adicionarItem("Pneus", AvaliacaoItem.BOM);
        devolucao.adicionarItem("Freios", AvaliacaoItem.REGULAR);

        locacao.encerrar(LocalDate.of(2026, 12, 6), 5300, devolucao, 50.0);
        System.out.println("Valor do atraso: R$ " + locacao.getValorAtraso());
        System.out.println("Valor final: R$ " + locacao.getValorFinal());
        System.out.println("Situação da moto: " + moto.getSituacao());

        Pagamento pg = locacao.gerarPagamento(1, FormaPagamento.PIX);
        System.out.println(pg);
        pg.confirmar(LocalDate.of(2026, 12, 6));
        System.out.println(pg);
    }
}