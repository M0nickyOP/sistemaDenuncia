package com.denuncias.model;

public enum StatusPreRegistro {
    PENDENTE("Pendente"),
    CORRECAO_SOLICITADA("Correção solicitada"),
    VALIDADO("Validado"),
    INDEFERIDO("Indeferido"),
    BOLETIM_GERADO("Boletim gerado");

    private final String descricao;

    StatusPreRegistro(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
