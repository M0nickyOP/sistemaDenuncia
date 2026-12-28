package com.denuncias.model;

public class Investigador extends Usuario {
    public Investigador(int id, String nome, String login, String senhaHash, boolean ativo) {
        super(id, nome, login, senhaHash, Perfil.INVESTIGADOR, ativo);
    }
}
