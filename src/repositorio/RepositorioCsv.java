package repositorio;

import excecoes.PersistenciaException;
import excecoes.ValidacaoException;
import interfaces.Repositorio;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public abstract class RepositorioCsv<T> implements Repositorio<T> {
    private final Path arquivo;
    private final List<T> registros = new ArrayList<>();
    private boolean carregado = false;

    protected RepositorioCsv(String caminho) {
        this.arquivo = Paths.get(caminho);
    }

    // Cada repositório concreto diz como converter objeto <-> linha
    protected abstract int obterId(T objeto);
    protected abstract String paraLinha(T objeto);
    protected abstract T deLinha(String linha);

    // Campos separados por ponto e vírgula
    protected static String[] dividir(String linha) {
        return linha.split(";", -1);
    }

    // Evita que o texto digitado quebre o formato do CSV
    protected static String texto(String valor) {
        if (valor == null) {
            return "";
        }
        return valor.replace(";", ",").replace("\n", " ").replace("\r", " ");
    }

    private void garantirCarregado() {
        if (carregado) {
            return;
        }
        carregado = true;
        if (!Files.exists(arquivo)) {
            return;
        }
        try {
            List<String> linhas = Files.readAllLines(arquivo, StandardCharsets.UTF_8);
            for (String linha : linhas) {
                if (linha.trim().isEmpty() || linha.startsWith("#")) {
                    continue;
                }
                registros.add(deLinha(linha));
            }
        } catch (IOException e) {
            throw new PersistenciaException("Erro ao ler " + arquivo + ": " + e.getMessage());
        }
    }

    private void gravar() {
        try {
            if (arquivo.getParent() != null) {
                Files.createDirectories(arquivo.getParent());
            }
            List<String> linhas = new ArrayList<>();
            for (T registro : registros) {
                linhas.add(paraLinha(registro));
            }
            Files.write(arquivo, linhas, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new PersistenciaException("Erro ao gravar " + arquivo + ": " + e.getMessage());
        }
    }

    @Override
    public void salvar(T objeto) {
        garantirCarregado();
        int id = obterId(objeto);
        if (buscarPorId(id).isPresent()) {
            throw new ValidacaoException("Já existe um registro com o ID " + id + ".");
        }
        registros.add(objeto);
        gravar();
    }

    @Override
    public Optional<T> buscarPorId(int id) {
        garantirCarregado();
        for (T registro : registros) {
            if (obterId(registro) == id) {
                return Optional.of(registro);
            }
        }
        return Optional.empty();
    }

    @Override
    public List<T> listarTodos() {
        garantirCarregado();
        return new ArrayList<>(registros);
    }

    @Override
    public void atualizar(T objeto) {
        garantirCarregado();
        int id = obterId(objeto);
        for (int i = 0; i < registros.size(); i++) {
            if (obterId(registros.get(i)) == id) {
                registros.set(i, objeto);
                gravar();
                return;
            }
        }
        throw new ValidacaoException("Registro com ID " + id + " não encontrado.");
    }

    @Override
    public void remover(int id) {
        garantirCarregado();
        boolean removido = registros.removeIf(r -> obterId(r) == id);
        if (!removido) {
            throw new ValidacaoException("Registro com ID " + id + " não encontrado.");
        }
        gravar();
    }

    // Próximo identificador livre (RN01: IDs gerados automaticamente)
    public int proximoId() {
        garantirCarregado();
        int maior = 0;
        for (T registro : registros) {
            maior = Math.max(maior, obterId(registro));
        }
        return maior + 1;
    }

    // Grava em disco o que está em memória (útil após alterar um objeto)
    public void persistir() {
        garantirCarregado();
        gravar();
    }
}