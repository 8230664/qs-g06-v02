package pt.feiravinhos;

public enum CategoriaMovimento {
    BILHETES(TipoMovimento.RECEITA),
    ESPACOS(TipoMovimento.RECEITA),
    PATROCINIOS(TipoMovimento.RECEITA),
    INSTALACOES(TipoMovimento.DESPESA),
    SEGURANCA(TipoMovimento.DESPESA),
    LIMPEZA(TipoMovimento.DESPESA),
    LOGISTICA(TipoMovimento.DESPESA);

    private final TipoMovimento tipo;

    CategoriaMovimento(TipoMovimento tipo) {
        this.tipo = tipo;
    }

    public TipoMovimento getTipoEsperado() {
        return tipo;
    }
}
