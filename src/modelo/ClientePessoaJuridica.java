package modelo;

import enums.SituacaoCadastral;
import java.time.LocalDate;

public class ClientePessoaJuridica extends Cliente {
    private String cnpj;
    private String razaoSocial;
    private String responsavelLegal;

    public ClientePessoaJuridica(int id, String nome, String telefone,
                                 String email, Endereco endereco,
                                 LocalDate dataCadastro, SituacaoCadastral situacao,
                                 String cnpj, String razaoSocial,
                                 String responsavelLegal) {
        super(id, nome, telefone, email, endereco, dataCadastro, situacao);
        this.cnpj = exigirTexto(cnpj, "CNPJ");
        this.razaoSocial = exigirTexto(razaoSocial, "razão social");
        this.responsavelLegal = exigirTexto(responsavelLegal, "responsável legal");
    }

    @Override
    public String getDocumento() {
        return cnpj;
    }

    public String getRazaoSocial() { return razaoSocial; }
    public String getResponsavelLegal() { return responsavelLegal; }

    @Override
    public String toString() {
        return super.toString() + " | CNPJ " + cnpj;
    }
}
