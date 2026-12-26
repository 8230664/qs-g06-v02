package pt.feiravinhos;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RelatorioFinanceiroTest {
    private final RelatorioFinanceiro relatorio =
            new RelatorioFinanceiro(new CalculadoraResultados());

    @Test
    void gerarResumoApresentaValoresCorretos() {
        List<MovimentoFinanceiro> movimentos = criarMovimentos();

        String esperado = "FEIRA DE VINHOS - RESUMO FINANCEIRO\n"
                + "Receitas: 100,00 EUR\n"
                + "Despesas: 30,00 EUR\n"
                + "Saldo: 70,00 EUR\n";

        assertEquals(esperado, relatorio.gerarResumo(movimentos));
    }

    @Test
    void gerarResumoSemMovimentosApresentaZeros() {
        String esperado = "FEIRA DE VINHOS - RESUMO FINANCEIRO\n"
                + "Receitas: 0,00 EUR\n"
                + "Despesas: 0,00 EUR\n"
                + "Saldo: 0,00 EUR\n";

        assertEquals(esperado, relatorio.gerarResumo(List.of()));
    }

    @Test
    void gerarListaApresentaMovimentosRegistados() {
        String resultado = relatorio.gerarLista(criarMovimentos());

        assertTrue(resultado.contains(
                "1. 2026-01-01 | RECEITA | BILHETES | Bilhetes | 100,00 EUR"));

        assertTrue(resultado.contains(
                "2. 2026-01-01 | DESPESA | LIMPEZA | Limpeza | 30,00 EUR"));
    }

    @Test
    void gerarListaSemMovimentosApresentaMensagem() {
        String resultado = relatorio.gerarLista(List.of());

        assertTrue(resultado.contains(
                "Ainda nao existem movimentos registados."));
    }

    @Test
    void interpretarSaldoSemMovimentos() {
        assertEquals("Ainda nao existem movimentos.",
                relatorio.interpretarSaldo(BigDecimal.ZERO, 0, 0));
    }

    @Test
    void interpretarSaldoApenasComDespesas() {
        assertEquals("A feira so apresenta despesas.",
                relatorio.interpretarSaldo(
                        new BigDecimal("-50.00"), 2, 0));
    }

    @Test
    void interpretarSaldoApenasComReceitas() {
        assertEquals("A feira so apresenta receitas.",
                relatorio.interpretarSaldo(
                        new BigDecimal("100.00"), 2, 2));
    }

    @Test
    void interpretarSaldoEquilibrado() {
        assertEquals("Receitas e despesas equilibradas.",
                relatorio.interpretarSaldo(BigDecimal.ZERO, 2, 1));
    }

    @Test
    void interpretarSaldoPositivo() {
        assertEquals("Saldo positivo.",
                relatorio.interpretarSaldo(
                        new BigDecimal("70.00"), 2, 1));
    }

    @Test
    void interpretarSaldoNegativo() {
        assertEquals("Saldo negativo.",
                relatorio.interpretarSaldo(
                        new BigDecimal("-70.00"), 2, 1));
    }

    @Test
    void interpretarSaldoPositivoComAtividadeDiversificada() {
        assertEquals("Saldo positivo com atividade diversificada.",
                relatorio.interpretarSaldo(
                        new BigDecimal("70.00"), 4, 2));
    }

    @Test
    void interpretarSaldoNegativoComAtividadeDiversificada() {
        assertEquals("Saldo negativo com atividade diversificada.",
                relatorio.interpretarSaldo(
                        new BigDecimal("-70.00"), 4, 2));
    }

    @Test
    void interpretarSaldoRejeitaContagensNegativas() {
        assertThrows(IllegalArgumentException.class,
                () -> relatorio.interpretarSaldo(
                        BigDecimal.ZERO, -1, 0));

        assertThrows(IllegalArgumentException.class,
                () -> relatorio.interpretarSaldo(
                        BigDecimal.ZERO, 2, -1));
    }

    private List<MovimentoFinanceiro> criarMovimentos() {
        LocalDate data = LocalDate.of(2026, 1, 1);

        return List.of(
                new MovimentoFinanceiro(
                        "Bilhetes", TipoMovimento.RECEITA,
                        CategoriaMovimento.BILHETES,
                        new BigDecimal("100.00"), data),
                new MovimentoFinanceiro(
                        "Limpeza", TipoMovimento.DESPESA,
                        CategoriaMovimento.LIMPEZA,
                        new BigDecimal("30.00"), data));
    }
}