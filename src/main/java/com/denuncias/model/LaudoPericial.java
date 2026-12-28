package com.denuncias.model;

import java.time.LocalDateTime;

public class LaudoPericial extends Prova {
    private final String perito;
    private final String numeroLaudo;

    public LaudoPericial(int id, int inqueritoId, String descricao, String perito, String numeroLaudo,
                         String nomeArquivo, String caminhoArquivo, int registradoPor, LocalDateTime dataRegistro) {
        super(id, inqueritoId, descricao, nomeArquivo, caminhoArquivo, registradoPor, dataRegistro);
        this.perito = perito;
        this.numeroLaudo = numeroLaudo;
    }

    @Override
    public TipoProva getTipo() {
        return TipoProva.LAUDO_PERICIAL;
    }

    public String getPerito() {
        return perito;
    }

    public String getNumeroLaudo() {
        return numeroLaudo;
    }
}
