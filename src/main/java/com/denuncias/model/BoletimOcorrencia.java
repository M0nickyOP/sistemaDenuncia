package com.denuncias.model;

import java.time.LocalDateTime;

public record BoletimOcorrencia(
        int id,
        String numero,
        int preRegistroId,
        int delegadoId,
        int escrivaoId,
        String tipoOcorrencia,
        String localDenuncia,
        LocalDateTime dataOcorrencia,
        String envolvidos,
        String descricao,
        StatusBoletim status,
        String parecerAnalise,
        LocalDateTime dataAnalise,
        String decisao,
        LocalDateTime dataDecisao,
        LocalDateTime dataGeracao) {
}
