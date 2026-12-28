package com.denuncias.model;

public enum StatusInquerito {
    EM_ANDAMENTO("Em andamento"),
    RELATORIO_EMITIDO("Relatório emitido"),
    ENCERRADO("Encerrado"),
    AUTOS_ENCAMINHADOS("Autos encaminhados");

    private final String descricao;

    StatusInquerito(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
