package com.denuncias.model;

public enum StatusBoletim {
    PENDENTE_ANALISE("Pendente de análise"),
    EM_ANALISE("Em análise"),
    INQUERITO_INSTAURADO("Inquérito instaurado"),
    ARQUIVADO("Arquivado"),
    TCO_LAVRADO("TCO lavrado");

    private final String descricao;

    StatusBoletim(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
