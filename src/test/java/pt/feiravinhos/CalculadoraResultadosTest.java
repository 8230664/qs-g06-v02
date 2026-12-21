package pt.feiravinhos;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CalculadoraResultadosTest {
    private final CalculadoraResultados calculadora = new CalculadoraResultados();

    @Test
    void totalPorTipoSomaApenasAsReceitas() {
        List<MovimentoFinanceiro> movimentos = List.of(
                movimento("Receita", TipoMovimento.RECEITA, CategoriaMovimento.BILHETES, "120.00"),
                movimento("Despesa", TipoMovimento.DESPESA, CategoriaMovimento.LIMPEZA, "30.00"));
        assertEquals(0, new BigDecimal("120.00")
                .compareTo(calculadora.totalPorTipo(movimentos, TipoMovimento.RECEITA)));
    }

    @Test
    void calcularSaldoSubtraiDespesasAsReceitas() {
        List<MovimentoFinanceiro> movimentos = List.of(
                movimento("Receita", TipoMovimento.RECEITA, CategoriaMovimento.ESPACOS, "90.00"),
                movimento("Despesa", TipoMovimento.DESPESA, CategoriaMovimento.SEGURANCA, "25.00"));
        assertEquals(0, new BigDecimal("65.00")
                .compareTo(calculadora.calcularSaldo(movimentos)));
    }

    private MovimentoFinanceiro movimento(String descricao, TipoMovimento tipo,
                                          CategoriaMovimento categoria, String valor) {
        return new MovimentoFinanceiro(descricao, tipo, categoria,
                new BigDecimal(valor), LocalDate.of(2026, 1, 1));
    }
}
