package pt.feiravinhos;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

public class MovimentoFinanceiro {
    private final String descricao;
    private final TipoMovimento tipo;
    private final CategoriaMovimento categoria;
    private final BigDecimal valor;
    private final LocalDate data;

    public MovimentoFinanceiro(String descricao, TipoMovimento tipo,
                               CategoriaMovimento categoria, BigDecimal valor, LocalDate data) {
        if (descricao == null || descricao.isBlank()) {
            throw new IllegalArgumentException("A descricao e obrigatoria.");
        }
        this.tipo = Objects.requireNonNull(tipo, "O tipo e obrigatorio.");
        this.categoria = Objects.requireNonNull(categoria, "A categoria e obrigatoria.");
        if (categoria.getTipoEsperado() != tipo) {
            throw new IllegalArgumentException("A categoria nao corresponde ao tipo.");
        }
        Objects.requireNonNull(valor, "O valor e obrigatorio.");
        if (valor.signum() <= 0) {
            throw new IllegalArgumentException("O valor tem de ser positivo.");
        }
        this.descricao = descricao.trim();
        this.valor = valor;
        this.data = Objects.requireNonNull(data, "A data e obrigatoria.");
    }

    public String getDescricao() {
        return descricao;
    }

    public TipoMovimento getTipo() {
        return tipo;
    }

    public CategoriaMovimento getCategoria() {
        return categoria;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public LocalDate getData() {
        return data;
    }
}
