package modelo;

import enums.SituacaoCadastral;
import excecoes.ValidacaoException;

public class Funcionario extends Pessoa {
    private String matricula;
    private String cargo;
    private double salario;
    private SituacaoCadastral situacao;

    public Funcionario(int id, String nome, String telefone, String email,
                       Endereco endereco, String matricula, String cargo,
                       double salario, SituacaoCadastral situacao) {
        super(id, nome, telefone, email, endereco);
        this.matricula = exigirTexto(matricula, "matrícula");
        this.cargo = exigirTexto(cargo, "cargo");
        if (salario < 0) {
            throw new ValidacaoException("O salário não pode ser negativo.");
        }
        this.salario = salario;
        this.situacao = situacao;
    }

    public String getMatricula() { return matricula; }
    public String getCargo() { return cargo; }
    public double getSalario() { return salario; }
    public SituacaoCadastral getSituacao() { return situacao; }

    public void inativar() {
        this.situacao = SituacaoCadastral.INATIVO;
    }

    @Override
    public String toString() {
        return super.toString() + " | Matrícula " + matricula + " | " + cargo;
    }
}