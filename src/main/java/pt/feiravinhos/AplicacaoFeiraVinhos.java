package pt.feiravinhos;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;
import java.util.Objects;



public class AplicacaoFeiraVinhos {
    private final Scanner scanner;
    private final GestorFinanceiro gestor;
    private final RelatorioFinanceiro relatorio;
    private final CalculadoraResultados calculadora;
    private boolean simulacaoExecutada;

    public AplicacaoFeiraVinhos(Scanner scanner) {
        this.scanner = Objects.requireNonNull(scanner, "Scanner obrigatorio.");
        FeiraVinhos feira = new FeiraVinhos("Feira de Vinhos");
        this.gestor = new GestorFinanceiro(feira);
        this.calculadora = new CalculadoraResultados();
        this.relatorio = new RelatorioFinanceiro(calculadora);
    }

    public static void main(String[] args) {
        new AplicacaoFeiraVinhos(new Scanner(System.in)).executar();
    }

    public void executar() {
        boolean continuar = true;
        while (continuar) {
            apresentarMenu();

            if (!scanner.hasNextLine()) {
                break;
            }

            String opcao = scanner.nextLine().trim();

            try {
                continuar = processarOpcao(opcao);
            } catch (IllegalArgumentException | IllegalStateException erro) {
                System.out.println("Não foi possível concluir a operação: " + erro.getMessage());
            }
        }
    }
    private void apresentarMenu() {
        System.out.println("\n============================================");
        System.out.print(relatorio.gerarResumo(gestor.listarTodos()));
        System.out.println("============================================");
        System.out.println("1. Registar receita");
        System.out.println("2. Registar despesa");
        System.out.println("3. Listar todos os movimentos");
        System.out.println("4. Filtrar movimentos por tipo");
        System.out.println("5. Consultar indicadores financeiros");
        System.out.println("6. Simulação de Utilização (dados de exemplo)");
        System.out.println("0. Sair");
        System.out.print("Opção: ");
    }

    private boolean processarOpcao(String opcao) {
        switch (opcao) {
            case "1":
                registarPeloMenu(TipoMovimento.RECEITA);
                break;
            case "2":
                registarPeloMenu(TipoMovimento.DESPESA);
                break;
            case "3":
                System.out.print(relatorio.gerarLista(gestor.listarTodos()));
                break;
            case "4":
                filtrarPeloMenu();
                break;
            case "5":
                apresentarIndicadores();
                break;
            case "6":
                simularUtilizacao();
                break;
            case "0":
                System.out.println("Até breve!");
                return false;
            default:
                System.out.println("Opção não reconhecida.");
        }
        return true;
    }



    private void registarPeloMenu(TipoMovimento tipo) {
        System.out.print("Descricao: ");
        String descricao = scanner.nextLine();
        System.out.println("Categorias disponíveis para " + tipo + ":");
        for (CategoriaMovimento categoria : CategoriaMovimento.values()) {
            if (categoria.getTipoEsperado() == tipo) {
                System.out.println("- " + categoria);
            }
        }
        System.out.print("Categoria (nome): ");
        CategoriaMovimento categoria = CategoriaMovimento.valueOf(
                scanner.nextLine().trim().toUpperCase(Locale.ROOT));
        System.out.print("Valor (exemplo: 25.50): ");
        BigDecimal valor = new BigDecimal(scanner.nextLine().trim().replace(',', '.'));
        gestor.registarMovimento(descricao, tipo, categoria, valor, LocalDate.now());
        System.out.println("Movimento registado com sucesso.");
    }

    private void filtrarPeloMenu() {
        System.out.print("Tipo (RECEITA ou DESPESA): ");
        TipoMovimento tipo = TipoMovimento.valueOf(
                scanner.nextLine().trim().toUpperCase(Locale.ROOT));
        System.out.print(relatorio.gerarLista(gestor.filtrarPorTipo(tipo)));
    }

    private void apresentarIndicadores() {
        List<MovimentoFinanceiro> movimentos = gestor.listarTodos();
        System.out.print(relatorio.gerarResumo(movimentos));
        try {
            System.out.println("Percentagem de despesas face às receitas: "
                    + calculadora.percentagemDespesas(movimentos).toPlainString() + "%");
        } catch (IllegalStateException erro) {
            System.out.println("Percentagem indisponível: " + erro.getMessage());
        }
    }

    private void simularUtilizacao() {
        if (simulacaoExecutada) {
            System.out.println("A simulação já foi executada. Não foram duplicados movimentos.");
            System.out.print(relatorio.gerarLista(gestor.listarTodos()));
            apresentarIndicadores();
            return;
        }
        LocalDate hoje = LocalDate.now();
        gestor.registarMovimento("Venda de bilhetes (exemplo)", TipoMovimento.RECEITA,
                CategoriaMovimento.BILHETES, new BigDecimal("350.00"), hoje);
        gestor.registarMovimento("Aluguer de espacos (exemplo)", TipoMovimento.RECEITA,
                CategoriaMovimento.ESPACOS, new BigDecimal("500.00"), hoje);
        gestor.registarMovimento("Servicos de seguranca (exemplo)", TipoMovimento.DESPESA,
                CategoriaMovimento.SEGURANCA, new BigDecimal("200.00"), hoje);
        gestor.registarMovimento("Servicos de limpeza (exemplo)", TipoMovimento.DESPESA,
                CategoriaMovimento.LIMPEZA, new BigDecimal("100.00"), hoje);
        simulacaoExecutada = true;
        System.out.println("\nForam inseridos quatro movimentos de exemplo.");
        System.out.println("Esta função permite experimentar a aplicação sem introdução manual de dados.");
        System.out.print(relatorio.gerarLista(gestor.listarTodos()));
        apresentarIndicadores();
    }
}
