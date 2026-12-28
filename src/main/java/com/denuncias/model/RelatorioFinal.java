package com.denuncias.model;

import java.time.LocalDateTime;

public record RelatorioFinal(
        int id,
        int inqueritoId,
        String conteudo,
        LocalDateTime dataEmissao,
        int delegadoId) {
}
