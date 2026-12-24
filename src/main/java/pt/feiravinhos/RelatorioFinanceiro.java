package pt.feiravinhos;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

public class RelatorioFinanceiro {
    private static final String TEXTO_CABECALHO = "FEIRA DE VINHOS - RESUMO FINANCEIRO";
    private final CalculadoraResultados calculadora;

    public RelatorioFinanceiro(CalculadoraResultados calculadora) {
        this.calculadora = Objects.requireNonNull(calculadora, "Calculadora obrigatoria.");
    }

    public String gerarResumo(List<MovimentoFinanceiro> movimentos) {
        BigDecimal receitas = calculadora.totalPorTipo(movimentos, TipoMovimento.RECEITA);
        BigDecimal despesas = calculadora.totalPorTipo(movimentos, TipoMovimento.DESPESA);
        BigDecimal saldo = calculadora.calcularSaldo(movimentos);
        return TEXTO_CABECALHO + "\n"
                + "Receitas: " + moeda(receitas) + "\n"
                + "Despesas: " + moeda(despesas) + "\n"
                + "Saldo: " + moeda(saldo) + "\n";
    }

    public String gerarLista(List<MovimentoFinanceiro> movimentos) {
        Objects.requireNonNull(movimentos, "A lista e obrigatoria.");
        StringBuilder texto = new StringBuilder();
        texto.append("-".repeat(42)).append("\n");
        if (movimentos.isEmpty()) {
            texto.append("Ainda nao existem movimentos registados.\n");
        }
        for (int i = 0; i < movimentos.size(); i++) {
            MovimentoFinanceiro m = movimentos.get(i);
            texto.append(i + 1).append(". ")
                    .append(m.getData()).append(" | ")
                    .append(m.getTipo()).append(" | ")
                    .append(m.getCategoria()).append(" | ")
                    .append(m.getDescricao()).append(" | ")
                    .append(moeda(m.getValor())).append("\n");
        }
        texto.append("-").append("\n");
        return texto.toString();
    }

    public String interpretarSaldo(BigDecimal saldo, int numeroMovimentos, int numeroReceitas) {
        Objects.requireNonNull(saldo, "O saldo e obrigatorio.");

        if (numeroMovimentos < 0 || numeroReceitas < 0) {
            throw new IllegalArgumentException("Contagens negativas.");
        }

        int sinalSaldo = saldo.signum();

        if (numeroMovimentos == 0) {
            return "Ainda nao existem movimentos.";
        }

        if (numeroReceitas == 0 && sinalSaldo < 0) {
            return "A feira so apresenta despesas.";
        }

        if (numeroReceitas == numeroMovimentos) {
            return "A feira so apresenta receitas.";
        }

        if (sinalSaldo == 0) {
            return "Receitas e despesas equilibradas.";
        }

        String interpretacao = sinalSaldo > 0
                ? "Saldo positivo"
                : "Saldo negativo";

        if (numeroMovimentos > 3) {
            return interpretacao + " com atividade diversificada.";
        }

        return interpretacao + ".";
    }

    private String moeda(BigDecimal valor) {
        return valor.setScale(2, java.math.RoundingMode.HALF_UP)
                .toPlainString().replace('.', ',') + " EUR";
    }


}
