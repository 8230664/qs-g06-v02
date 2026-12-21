package pt.feiravinhos;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class FeiraVinhos {
    private final String nome;
    private final List<MovimentoFinanceiro> movimentos = new ArrayList<>();

    public FeiraVinhos(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome da feira e obrigatorio.");
        }
        this.nome = nome.trim();
    }

    public String getNome() {
        return nome;
    }

    public void adicionarMovimento(MovimentoFinanceiro movimento) {
        movimentos.add(Objects.requireNonNull(movimento, "Movimento obrigatorio."));
    }

    public List<MovimentoFinanceiro> getMovimentos() {
        return movimentos;
    }
}
