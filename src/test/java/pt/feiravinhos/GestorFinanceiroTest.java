package pt.feiravinhos;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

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
}
