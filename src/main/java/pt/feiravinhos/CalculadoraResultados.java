package pt.feiravinhos;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Objects;

public class CalculadoraResultados {
    public BigDecimal totalPorTipo(List<MovimentoFinanceiro> movimentos, TipoMovimento tipo) {
        Objects.requireNonNull(movimentos, "Os movimentos sao obrigatorios.");
        Objects.requireNonNull(tipo, "O tipo e obrigatorio.");
        BigDecimal TOTAL_movimentos = BigDecimal.ZERO;
        for (MovimentoFinanceiro movimento : movimentos) {
            Objects.requireNonNull(movimento, "Nao pode haver movimentos nulos.");
            if (movimento.getTipo() == tipo) {
                TOTAL_movimentos = TOTAL_movimentos.add(movimento.getValor());
            }
        }
        return TOTAL_movimentos;
    }

    public BigDecimal calcularSaldo(List<MovimentoFinanceiro> movimentos) {
        Objects.requireNonNull(movimentos, "Os movimentos sao obrigatorios.");
        BigDecimal receitas = totalPorTipo(movimentos, TipoMovimento.RECEITA);
        BigDecimal despesas = totalPorTipo(movimentos, TipoMovimento.DESPESA);
        BigDecimal saldo = receitas.subtract(despesas);
        return saldo;
    }

    /**
     * Devolve a percentagem de despesas face as receitas, com duas casas decimais.
     * Nao havendo receitas nem despesas, devolve zero. Existindo despesas sem
     * receitas, lanca IllegalStateException por falta de denominador valido.
     */
    public BigDecimal percentagemDespesas(List<MovimentoFinanceiro> movimentos) {
        Objects.requireNonNull(movimentos, "Os movimentos sao obrigatorios.");
        BigDecimal receitas = totalPorTipo(movimentos, TipoMovimento.RECEITA);
        BigDecimal despesas = totalPorTipo(movimentos, TipoMovimento.DESPESA);
        if (receitas.signum() == 0) {
            if (despesas.signum() == 0) {
                return new BigDecimal("0.00");
            }
            throw new IllegalStateException("Nao e possivel calcular a percentagem sem receitas.");
        }
        BigDecimal resultado = despesas.multiply(new BigDecimal("100"))
                .divide(receitas, 2, RoundingMode.HALF_UP);
        return resultado;
    }
}
