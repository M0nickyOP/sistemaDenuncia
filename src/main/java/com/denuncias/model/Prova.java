package com.denuncias.model;

import java.time.LocalDateTime;

public abstract class Prova {
    private final int id;
    private final int inqueritoId;
    private final String descricao;
    private final String nomeArquivo;
    private final String caminhoArquivo;
    private final int registradoPor;
    private final LocalDateTime dataRegistro;

    protected Prova(int id, int inqueritoId, String descricao, String nomeArquivo, String caminhoArquivo,
                    int registradoPor, LocalDateTime dataRegistro) {
        this.id = id;
        this.inqueritoId = inqueritoId;
        this.descricao = descricao;
        this.nomeArquivo = nomeArquivo;
        this.caminhoArquivo = caminhoArquivo;
        this.registradoPor = registradoPor;
        this.dataRegistro = dataRegistro;
    }

    public abstract TipoProva getTipo();

    public int getId() {
        return id;
    }

    public int getInqueritoId() {
        return inqueritoId;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getNomeArquivo() {
        return nomeArquivo;
    }

    public String getCaminhoArquivo() {
        return caminhoArquivo;
    }

    public int getRegistradoPor() {
        return registradoPor;
    }

    public LocalDateTime getDataRegistro() {
        return dataRegistro;
    }
}
