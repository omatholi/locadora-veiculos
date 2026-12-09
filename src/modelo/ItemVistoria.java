package modelo;

import enums.AvaliacaoItem;

public class ItemVistoria {
    private String nome;
    private AvaliacaoItem avaliacao;

    ItemVistoria(String nome, AvaliacaoItem avaliacao) {
        this.nome = Pessoa.exigirTexto(nome, "nome do item");
        if (avaliacao == null) {
            throw new excecoes.ValidacaoException("A avaliação do item é obrigatória.");
        }
        this.avaliacao = avaliacao;
    }

    public String getNome() { return nome; }
    public AvaliacaoItem getAvaliacao() { return avaliacao; }

    @Override
    public String toString() {
        return nome + ": " + avaliacao;
    }
}