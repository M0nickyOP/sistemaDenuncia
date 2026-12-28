package com.denuncias.model;

public class Escrivao extends Usuario {
    public Escrivao(int id, String nome, String login, String senhaHash, boolean ativo) {
        super(id, nome, login, senhaHash, Perfil.ESCRIVAO, ativo);
    }
}
