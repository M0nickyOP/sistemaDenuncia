package com.denuncias.model;

public enum Perfil {
    CIDADAO("Cidadão"),
    ESCRIVAO("Escrivão"),
    DELEGADO("Delegado"),
    INVESTIGADOR("Investigador");

    private final String descricao;

    Perfil(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
