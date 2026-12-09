package modelo;

import enums.SituacaoCadastral;
import enums.SituacaoVeiculo;
import enums.FormaPagamento;
import enums.TipoVistoria;
import excecoes.ValidacaoException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Locacao {
    private int id;
    private Cliente cliente;
    private Funcionario funcionario;
    private Veiculo veiculo;
    private LocalDate dataRetirada;
    private LocalDate dataPrevistaDevolucao;
    private LocalDate dataEfetivaDevolucao;
    private double quilometragemInicial;
    private double quilometragemFinal;
    private double diariaContratada;   // RN08: guarda a tarifa da época
    private double valorPrevisto;
    private double valorAtraso;
    private double custosAdicionais;
    private double valorFinal;
    private Vistoria vistoriaRetirada;
    private Vistoria vistoriaDevolucao;
    private Pagamento pagamento;
    private boolean encerrada;

    public Locacao(int id, Cliente cliente, Funcionario funcionario,
                   Veiculo veiculo, LocalDate dataRetirada,
                   LocalDate dataPrevistaDevolucao, double quilometragemInicial,
                   Vistoria vistoriaRetirada) {
        if (id <= 0) {
            throw new ValidacaoException("ID de locação inválido.");
        }
        if (cliente == null || funcionario == null || veiculo == null
                || dataRetirada == null || dataPrevistaDevolucao == null
                || vistoriaRetirada == null) {
            throw new ValidacaoException("Todos os dados da locação são obrigatórios.");
        }
        if (cliente.getSituacao() != SituacaoCadastral.ATIVO) {
            throw new ValidacaoException("O cliente está inativo.");
        }
        if (funcionario.getSituacao() != SituacaoCadastral.ATIVO) {
            throw new ValidacaoException("O funcionário está inativo.");
        }
        if (dataPrevistaDevolucao.isBefore(dataRetirada)) {
            throw new ValidacaoException("A data prevista não pode ser anterior à retirada.");
        }
        if (quilometragemInicial < veiculo.getQuilometragem()) {
            throw new ValidacaoException("A quilometragem inicial não pode ser menor que a do veículo.");
        }
        if (vistoriaRetirada.getTipo() != TipoVistoria.RETIRADA) {
            throw new ValidacaoException("A vistoria inicial deve ser do tipo RETIRADA.");
        }

        veiculo.locar(); // RN02: lança exceção se não estiver DISPONIVEL

        this.id = id;
        this.cliente = cliente;
        this.funcionario = funcionario;
        this.veiculo = veiculo;
        this.dataRetirada = dataRetirada;
        this.dataPrevistaDevolucao = dataPrevistaDevolucao;
        this.quilometragemInicial = quilometragemInicial;
        this.vistoriaRetirada = vistoriaRetirada;
        this.diariaContratada = veiculo.getValorDiaria();
        this.valorPrevisto = veiculo.calcularValorLocacao(diariaContratada, diasPrevistos());
    }

    private int diasPrevistos() {
        return (int) ChronoUnit.DAYS.between(dataRetirada, dataPrevistaDevolucao);
    }

    public void encerrar(LocalDate dataEfetiva, double quilometragemFinal,
                         Vistoria vistoriaFinal, double custosAdicionais) {
        if (encerrada) {
            throw new ValidacaoException("A locação já foi encerrada.");
        }
        if (dataEfetiva == null || dataEfetiva.isBefore(dataRetirada)) {
            throw new ValidacaoException("Data de devolução inválida.");
        }
        if (quilometragemFinal < quilometragemInicial) {
            throw new ValidacaoException("A quilometragem final não pode ser menor que a inicial.");
        }
        if (custosAdicionais < 0) {
            throw new ValidacaoException("Os custos adicionais não podem ser negativos.");
        }
        if (vistoriaFinal == null || vistoriaFinal.getTipo() != TipoVistoria.DEVOLUCAO) {
            throw new ValidacaoException("A vistoria final deve ser do tipo DEVOLUCAO.");
        }

        // RN04: diárias em atraso + multa de 20%
        int diasAtraso = (int) ChronoUnit.DAYS.between(dataPrevistaDevolucao, dataEfetiva);
        double atraso = 0;
        if (diasAtraso > 0) {
            atraso = veiculo.calcularValorLocacao(diariaContratada, diasAtraso) * 1.20;
        }

        veiculo.atualizarQuilometragem(quilometragemFinal);
        if (vistoriaFinal.temDanos()) {
            veiculo.alterarSituacao(SituacaoVeiculo.MANUTENCAO);
        } else {
            veiculo.devolver();
        }

        this.dataEfetivaDevolucao = dataEfetiva;
        this.quilometragemFinal = quilometragemFinal;
        this.vistoriaDevolucao = vistoriaFinal;
        this.custosAdicionais = custosAdicionais;
        this.valorAtraso = atraso;
        // RN05: Vf = Vl + Va + Vc
        this.valorFinal = valorPrevisto + valorAtraso + custosAdicionais;
        this.encerrada = true;
    }

    // RN09: só gera pagamento depois de apurado o valor final
    public Pagamento gerarPagamento(int idPagamento, FormaPagamento forma) {
        if (!encerrada) {
            throw new ValidacaoException("A locação em andamento não pode ser paga antes da apuração do valor final.");
        }
        if (pagamento != null) {
            throw new ValidacaoException("Esta locação já possui pagamento.");
        }
        pagamento = new Pagamento(idPagamento, valorFinal, forma);
        return pagamento;
    }

    public boolean estaAtrasada(LocalDate hoje) {
        return !encerrada && hoje.isAfter(dataPrevistaDevolucao);
    }

    public int getId() { return id; }
    public Cliente getCliente() { return cliente; }
    public Funcionario getFuncionario() { return funcionario; }
    public Veiculo getVeiculo() { return veiculo; }
    public LocalDate getDataRetirada() { return dataRetirada; }
    public LocalDate getDataPrevistaDevolucao() { return dataPrevistaDevolucao; }
    public LocalDate getDataEfetivaDevolucao() { return dataEfetivaDevolucao; }
    public double getQuilometragemInicial() { return quilometragemInicial; }
    public double getQuilometragemFinal() { return quilometragemFinal; }
    public double getDiariaContratada() { return diariaContratada; }
    public double getValorPrevisto() { return valorPrevisto; }
    public double getValorAtraso() { return valorAtraso; }
    public double getCustosAdicionais() { return custosAdicionais; }
    public double getValorFinal() { return valorFinal; }
    public Vistoria getVistoriaRetirada() { return vistoriaRetirada; }
    public Vistoria getVistoriaDevolucao() { return vistoriaDevolucao; }
    public Pagamento getPagamento() { return pagamento; }
    public boolean isEncerrada() { return encerrada; }

    @Override
    public String toString() {
        return "Locação [" + id + "] " + cliente.getNome() + " | " + veiculo.getPlaca()
                + " | " + dataRetirada + " a " + dataPrevistaDevolucao
                + " | " + (encerrada ? "ENCERRADA" : "EM ANDAMENTO");
    }
}