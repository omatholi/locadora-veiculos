package modelo;

import enums.SituacaoCadastral;
import java.time.LocalDate;

public class ClientePessoaFisica extends Cliente {
    private String cpf;
    private String cnh;
    private LocalDate dataNascimento;

    public ClientePessoaFisica(int id, String nome, String telefone,
                               String email, Endereco endereco,
                               LocalDate dataCadastro, SituacaoCadastral situacao,
                               String cpf, String cnh, LocalDate dataNascimento) {
        super(id, nome, telefone, email, endereco, dataCadastro, situacao);
        this.cpf = exigirTexto(cpf, "CPF");
        this.cnh = exigirTexto(cnh, "CNH");
        this.dataNascimento = dataNascimento;
    }

    @Override
    public String getDocumento() {
        return cpf;
    }

    public String getCnh() { return cnh; }
    public LocalDate getDataNascimento() { return dataNascimento; }

    @Override
    public String toString() {
        return super.toString() + " | CPF " + cpf;
    }
}