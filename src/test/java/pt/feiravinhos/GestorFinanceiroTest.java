package pt.feiravinhos;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class GestorFinanceiroTest {
    @Test
    void registarMovimentoRejeitaValorNegativo() {
        GestorFinanceiro gestor = new GestorFinanceiro(new FeiraVinhos("Feira"));
        assertThrows(IllegalArgumentException.class, () -> gestor.registarMovimento(
                "Bilhetes", TipoMovimento.RECEITA, CategoriaMovimento.BILHETES,
                new BigDecimal("-1.00"), LocalDate.of(2026, 1, 1)));
        assertEquals(0, gestor.listarTodos().size());
    }

    @Test
    void registarMovimentoValido() {
        GestorFinanceiro gestor = new GestorFinanceiro(
                new FeiraVinhos("Feira"));

        gestor.registarMovimento(
                "Bilhetes", TipoMovimento.RECEITA,
                CategoriaMovimento.BILHETES,
                new BigDecimal("100.00"), LocalDate.of(2026, 1, 1));

        List<MovimentoFinanceiro> movimentos = gestor.listarTodos();

        assertEquals(1, movimentos.size());
        assertEquals("Bilhetes", movimentos.get(0).getDescricao());
        assertEquals(TipoMovimento.RECEITA, movimentos.get(0).getTipo());
        assertEquals(CategoriaMovimento.BILHETES,
                movimentos.get(0).getCategoria());
        assertEquals(0, new BigDecimal("100.00")
                .compareTo(movimentos.get(0).getValor()));
        assertEquals(LocalDate.of(2026, 1, 1),
                movimentos.get(0).getData());
    }

    @Test
    void registarMovimentoRejeitaTipoNulo() {
        GestorFinanceiro gestor = new GestorFinanceiro(
                new FeiraVinhos("Feira"));

        assertThrows(IllegalArgumentException.class,
                () -> gestor.registarMovimento(
                        "Bilhetes", null,
                        CategoriaMovimento.BILHETES,
                        new BigDecimal("100.00"),
                        LocalDate.of(2026, 1, 1)));

        assertEquals(0, gestor.listarTodos().size());
    }

    @Test
    void listarTodosProtegeListaOriginal() {
        GestorFinanceiro gestor = criarGestorComMovimentos();

        List<MovimentoFinanceiro> movimentos = gestor.listarTodos();
        movimentos.clear();

        assertEquals(3, gestor.listarTodos().size());
    }

    @Test
    void filtrarPorTipoDevolveApenasReceitas() {
        GestorFinanceiro gestor = criarGestorComMovimentos();

        List<MovimentoFinanceiro> resultados =
                gestor.filtrarPorTipo(TipoMovimento.RECEITA);

        assertEquals(2, resultados.size());
        assertEquals(TipoMovimento.RECEITA, resultados.get(0).getTipo());
        assertEquals(TipoMovimento.RECEITA, resultados.get(1).getTipo());
    }

    @Test
    void filtrarPorTipoECategoriaDevolveMovimentosCorretos() {
        GestorFinanceiro gestor = criarGestorComMovimentos();

        List<MovimentoFinanceiro> resultados =
                gestor.filtrarPorTipoECategoria(
                        TipoMovimento.RECEITA,
                        CategoriaMovimento.BILHETES);

        assertEquals(1, resultados.size());
        assertEquals("Venda de bilhetes",
                resultados.get(0).getDescricao());
    }

    @Test
    void pesquisarDescricaoIgnoraMaiusculasEEspacos() {
        GestorFinanceiro gestor = criarGestorComMovimentos();

        List<MovimentoFinanceiro> resultados =
                gestor.pesquisarDescricao("  BILHETES  ");

        assertEquals(1, resultados.size());
        assertEquals("Venda de bilhetes",
                resultados.get(0).getDescricao());
    }

    @Test
    void pesquisarDescricaoSemResultados() {
        GestorFinanceiro gestor = criarGestorComMovimentos();

        assertEquals(0, gestor.pesquisarDescricao("Inexistente").size());
    }

    @Test
    void pesquisarDescricaoRejeitaTermoNulo() {
        GestorFinanceiro gestor = criarGestorComMovimentos();

        assertThrows(IllegalArgumentException.class,
                () -> gestor.pesquisarDescricao(null));
    }

    private GestorFinanceiro criarGestorComMovimentos() {
        GestorFinanceiro gestor = new GestorFinanceiro(
                new FeiraVinhos("Feira"));

        LocalDate data = LocalDate.of(2026, 1, 1);

        gestor.registarMovimento(
                "Venda de bilhetes", TipoMovimento.RECEITA,
                CategoriaMovimento.BILHETES,
                new BigDecimal("100.00"), data);

        gestor.registarMovimento(
                "Aluguer de espacos", TipoMovimento.RECEITA,
                CategoriaMovimento.ESPACOS,
                new BigDecimal("200.00"), data);

        gestor.registarMovimento(
                "Servicos de limpeza", TipoMovimento.DESPESA,
                CategoriaMovimento.LIMPEZA,
                new BigDecimal("50.00"), data);

        return gestor;
    }

}
