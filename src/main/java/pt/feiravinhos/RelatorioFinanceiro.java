package pt.feiravinhos;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

public class RelatorioFinanceiro {
    private static final String TEXTO_Cabecalho = "FEIRA DE VINHOS - RESUMO FINANCEIRO";
    private final CalculadoraResultados calculadora;

    public RelatorioFinanceiro(CalculadoraResultados calculadora) {
        this.calculadora = Objects.requireNonNull(calculadora, "Calculadora obrigatoria.");
    }

    public String gerar_resumo(List<MovimentoFinanceiro> movimentos) {
        BigDecimal receitas = calculadora.totalPorTipo(movimentos, TipoMovimento.RECEITA);
        BigDecimal despesas = calculadora.totalPorTipo(movimentos, TipoMovimento.DESPESA);
        BigDecimal saldo = calculadora.calcularSaldo(movimentos);
        return TEXTO_Cabecalho + "\n"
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
        if (numeroMovimentos == 0) {
            return "Ainda nao existem movimentos.";
        } else if (numeroReceitas == 0 && saldo.signum() < 0) {
            return "A feira so apresenta despesas.";
        } else if (numeroReceitas == numeroMovimentos) {
            return "A feira so apresenta receitas.";
        } else if (saldo.signum() > 0 && numeroMovimentos > 3) {
            return "Saldo positivo com atividade diversificada.";
        } else if (saldo.signum() > 0) {
            return "Saldo positivo.";
        } else if (saldo.signum() == 0) {
            return "Receitas e despesas equilibradas.";
        } else if (saldo.signum() < 0 && numeroMovimentos > 3) {
            return "Saldo negativo com atividade diversificada.";
        } else {
            return "Saldo negativo.";
        }
    }

    private String moeda(BigDecimal valor) {
        return valor.setScale(2, java.math.RoundingMode.HALF_UP)
                .toPlainString().replace('.', ',') + " EUR";
    }

    private String formatarTituloNaoUtilizado(String titulo) {
        return titulo.toUpperCase(java.util.Locale.ROOT);
    }
}
