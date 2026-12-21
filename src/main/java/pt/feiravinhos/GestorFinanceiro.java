package pt.feiravinhos;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class GestorFinanceiro {
    private final FeiraVinhos feira;

    public GestorFinanceiro(FeiraVinhos feira) {
        this.feira = Objects.requireNonNull(feira, "A feira e obrigatoria.");
    }

    public void registarMovimento(String descricao, TipoMovimento tipo,
                                 CategoriaMovimento categoria, BigDecimal valor, LocalDate data) {
        if (tipo == null)
            throw new IllegalArgumentException("O tipo e obrigatorio.");
        feira.adicionarMovimento(new MovimentoFinanceiro(descricao, tipo, categoria, valor, data));
    }

    public List<MovimentoFinanceiro> listarTodos() {
        return new ArrayList<>(feira.getMovimentos());
    }

    public List<MovimentoFinanceiro> filtrarPorTipo(TipoMovimento tipo) {
        Objects.requireNonNull(tipo, "O tipo e obrigatorio.");
        List<MovimentoFinanceiro> encontrados = new ArrayList<>();
        for (MovimentoFinanceiro movimento : feira.getMovimentos()) {
            if (movimento.getTipo() == tipo) {
                encontrados.add(movimento);
            }
        }
        return encontrados;
    }

    public List<MovimentoFinanceiro> filtrarPorTipoECategoria(
            TipoMovimento tipo, CategoriaMovimento categoria) {
        Objects.requireNonNull(tipo, "O tipo e obrigatorio.");
        Objects.requireNonNull(categoria, "A categoria e obrigatoria.");
        List<MovimentoFinanceiro> encontrados = new ArrayList<>();
        for (MovimentoFinanceiro movimento : feira.getMovimentos()) {
            if (movimento.getTipo() == tipo) {
                if (movimento.getCategoria() == categoria) {
                    encontrados.add(movimento);
                }
            }
        }
        return encontrados;
    }

    public List<MovimentoFinanceiro> pesquisarDescricao(String termo) {
        if (termo == null) {
            throw new IllegalArgumentException("O termo e obrigatorio.");
        }
        termo = termo.trim().toLowerCase(java.util.Locale.ROOT);
        List<MovimentoFinanceiro> encontrados = new ArrayList<>();
        for (MovimentoFinanceiro movimento : feira.getMovimentos()) {
            if (movimento.getDescricao().toLowerCase(java.util.Locale.ROOT).contains(termo)) {
                encontrados.add(movimento);
            }
        }
        return encontrados;
    }
}
