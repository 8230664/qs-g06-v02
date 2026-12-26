package pt.feiravinhos;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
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

    @Test
    void totalPorTipoSomaApenasAsDespesas() {
        List<MovimentoFinanceiro> movimentos = List.of(
                movimento("Receita", TipoMovimento.RECEITA,
                        CategoriaMovimento.BILHETES, "120.00"),
                movimento("Despesa", TipoMovimento.DESPESA,
                        CategoriaMovimento.LIMPEZA, "30.00"),
                movimento("Despesa", TipoMovimento.DESPESA,
                        CategoriaMovimento.SEGURANCA, "20.00"));

        assertEquals(0, new BigDecimal("50.00")
                .compareTo(calculadora.totalPorTipo(
                        movimentos, TipoMovimento.DESPESA)));
    }

    @Test
    void totalPorTipoDevolveZeroParaListaVazia() {
        assertEquals(0, BigDecimal.ZERO.compareTo(
                calculadora.totalPorTipo(
                        List.of(), TipoMovimento.RECEITA)));
    }

    @Test
    void calcularSaldoDevolveValorNegativo() {
        List<MovimentoFinanceiro> movimentos = List.of(
                movimento("Receita", TipoMovimento.RECEITA,
                        CategoriaMovimento.BILHETES, "50.00"),
                movimento("Despesa", TipoMovimento.DESPESA,
                        CategoriaMovimento.LIMPEZA, "80.00"));

        assertEquals(0, new BigDecimal("-30.00")
                .compareTo(calculadora.calcularSaldo(movimentos)));
    }

    @Test
    void calcularSaldoDevolveZeroQuandoEquilibrado() {
        List<MovimentoFinanceiro> movimentos = List.of(
                movimento("Receita", TipoMovimento.RECEITA,
                        CategoriaMovimento.BILHETES, "50.00"),
                movimento("Despesa", TipoMovimento.DESPESA,
                        CategoriaMovimento.LIMPEZA, "50.00"));

        assertEquals(0, BigDecimal.ZERO
                .compareTo(calculadora.calcularSaldo(movimentos)));
    }

    @Test
    void percentagemDespesasCalculaValorArredondado() {
        List<MovimentoFinanceiro> movimentos = List.of(
                movimento("Receita", TipoMovimento.RECEITA,
                        CategoriaMovimento.BILHETES, "850.00"),
                movimento("Despesa", TipoMovimento.DESPESA,
                        CategoriaMovimento.LIMPEZA, "300.00"));

        assertEquals(new BigDecimal("35.29"),
                calculadora.percentagemDespesas(movimentos));
    }

    @Test
    void percentagemDespesasDevolveZeroSemMovimentos() {
        assertEquals(new BigDecimal("0.00"),
                calculadora.percentagemDespesas(List.of()));
    }

    @Test
    void percentagemDespesasLancaExcecaoSemReceitas() {
        List<MovimentoFinanceiro> movimentos = List.of(
                movimento("Despesa", TipoMovimento.DESPESA,
                        CategoriaMovimento.LIMPEZA, "50.00"));

        assertThrows(IllegalStateException.class,
                () -> calculadora.percentagemDespesas(movimentos));
    }


    private MovimentoFinanceiro movimento(String descricao, TipoMovimento tipo,
                                          CategoriaMovimento categoria, String valor) {
        return new MovimentoFinanceiro(descricao, tipo, categoria,
                new BigDecimal(valor), LocalDate.of(2026, 1, 1));
    }
}
