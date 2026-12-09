package modelo;

import excecoes.ValidacaoException;

public abstract class Pessoa {
    private int id;
    private String nome;
    private String telefone;
    private String email;
    private Endereco endereco;

    public Pessoa(int id, String nome, String telefone,
                  String email, Endereco endereco) {
        if (id <= 0) {
            throw new ValidacaoException("ID inválido.");
        }
        this.id = id;
        setNome(nome);
        setTelefone(telefone);
        setEmail(email);
        this.endereco = endereco;
    }

    protected static String exigirTexto(String valor, String campo) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new ValidacaoException("O campo " + campo + " é obrigatório.");
        }
        return valor.trim();
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getTelefone() { return telefone; }
    public String getEmail() { return email; }
    public Endereco getEndereco() { return endereco; }

    public void setNome(String nome) {
        this.nome = exigirTexto(nome, "nome");
    }

    public void setTelefone(String telefone) {
        this.telefone = exigirTexto(telefone, "telefone");
    }

    public void setEmail(String email) {
        this.email = exigirTexto(email, "e-mail");
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    @Override
    public String toString() {
        return "[" + id + "] " + nome + " | " + telefone + " | " + email;
    }
}