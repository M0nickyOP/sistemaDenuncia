package com.denuncias.model;

public class Usuario {
    private final int id;
    private final String nome;
    private final String login;
    private final String senhaHash;
    private final Perfil perfil;
    private final boolean ativo;

    public Usuario(int id, String nome, String login, String senhaHash, Perfil perfil, boolean ativo) {
        this.id = id;
        this.nome = nome;
        this.login = login;
        this.senhaHash = senhaHash;
        this.perfil = perfil;
        this.ativo = ativo;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getLogin() {
        return login;
    }

    public String getSenhaHash() {
        return senhaHash;
    }

    public Perfil getPerfil() {
        return perfil;
    }

    public boolean isAtivo() {
        return ativo;
    }
}
