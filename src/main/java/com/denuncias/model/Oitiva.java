package com.denuncias.model;

import java.time.LocalDateTime;

public class Oitiva extends Prova {
    private final String pessoaOuvida;

    public Oitiva(int id, int inqueritoId, String descricao, String pessoaOuvida, String nomeArquivo,
                  String caminhoArquivo, int registradoPor, LocalDateTime dataRegistro) {
        super(id, inqueritoId, descricao, nomeArquivo, caminhoArquivo, registradoPor, dataRegistro);
        this.pessoaOuvida = pessoaOuvida;
    }

    @Override
    public TipoProva getTipo() {
        return TipoProva.OITIVA;
    }

    public String getPessoaOuvida() {
        return pessoaOuvida;
    }
}
