package com.denuncias.model;

public class Delegado extends Usuario {
    public Delegado(int id, String nome, String login, String senhaHash, boolean ativo) {
        super(id, nome, login, senhaHash, Perfil.DELEGADO, ativo);
    }
}
