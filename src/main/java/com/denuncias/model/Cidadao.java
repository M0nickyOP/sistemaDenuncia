package com.denuncias.model;

public class Cidadao extends Usuario {
    private final String cpf;
    private final String estadoCivil;
    private final String genero;
    private final String profissao;
    private final String telefone;

    public Cidadao(int id, String nome, String login, String senhaHash, boolean ativo, String cpf,
                   String estadoCivil, String genero, String profissao, String telefone) {
        super(id, nome, login, senhaHash, Perfil.CIDADAO, ativo);
        this.cpf = cpf;
        this.estadoCivil = estadoCivil;
        this.genero = genero;
        this.profissao = profissao;
        this.telefone = telefone;
    }

    public String getCpf() {
        return cpf;
    }

    public String getEstadoCivil() {
        return estadoCivil;
    }

    public String getGenero() {
        return genero;
    }

    public String getProfissao() {
        return profissao;
    }

    public String getTelefone() {
        return telefone;
    }
}
