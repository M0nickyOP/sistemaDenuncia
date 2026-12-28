package com.denuncias.model;

public enum TipoProva {
    OITIVA("Oitiva"),
    LAUDO_PERICIAL("Laudo pericial");

    private final String descricao;

    TipoProva(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
