package modelo;

import enums.SituacaoCadastral;
import java.time.LocalDate;

public abstract class Cliente extends Pessoa {
    private LocalDate dataCadastro;
    private SituacaoCadastral situacao;

    public Cliente(int id, String nome, String telefone, String email,
                   Endereco endereco, LocalDate dataCadastro,
                   SituacaoCadastral situacao) {
        super(id, nome, telefone, email, endereco);
        this.dataCadastro = dataCadastro;
        this.situacao = situacao;
    }

    public abstract String getDocumento();

    public LocalDate getDataCadastro() { return dataCadastro; }
    public SituacaoCadastral getSituacao() { return situacao; }

    public void inativar() {
        this.situacao = SituacaoCadastral.INATIVO;
    }

    public void ativar() {
        this.situacao = SituacaoCadastral.ATIVO;
    }
}
