package modelo;

import enums.AvaliacaoItem;
import enums.TipoVistoria;
import excecoes.ValidacaoException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Vistoria {
    private TipoVistoria tipo;
    private LocalDate data;
    private int nivelCombustivel;
    private String observacoes = "";
    private String danos = "";
    private final List<ItemVistoria> itens = new ArrayList<>();

    public Vistoria(TipoVistoria tipo, LocalDate data, int nivelCombustivel) {
        if (tipo == null || data == null) {
            throw new ValidacaoException("Tipo e data da vistoria são obrigatórios.");
        }
        if (nivelCombustivel < 0 || nivelCombustivel > 100) {
            throw new ValidacaoException("O nível de combustível deve estar entre 0 e 100.");
        }
        this.tipo = tipo;
        this.data = data;
        this.nivelCombustivel = nivelCombustivel;
    }

    // Composição: os itens só nascem aqui dentro
    public void adicionarItem(String nome, AvaliacaoItem avaliacao) {
        itens.add(new ItemVistoria(nome, avaliacao));
    }

    public boolean temDanos() {
        if (!danos.isEmpty()) {
            return true;
        }
        for (ItemVistoria item : itens) {
            if (item.getAvaliacao() == AvaliacaoItem.DANIFICADO) {
                return true;
            }
        }
        return false;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes == null ? "" : observacoes.trim();
    }

    public void setDanos(String danos) {
        this.danos = danos == null ? "" : danos.trim();
    }

    public TipoVistoria getTipo() { return tipo; }
    public LocalDate getData() { return data; }
    public int getNivelCombustivel() { return nivelCombustivel; }
    public String getObservacoes() { return observacoes; }
    public String getDanos() { return danos; }

    public List<ItemVistoria> getItens() {
        return Collections.unmodifiableList(itens);
    }

    @Override
    public String toString() {
        return "Vistoria " + tipo + " em " + data + " | combustível " + nivelCombustivel
                + "% | itens: " + itens;
    }
}