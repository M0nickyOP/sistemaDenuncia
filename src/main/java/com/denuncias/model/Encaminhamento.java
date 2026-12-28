package com.denuncias.model;

import java.time.LocalDateTime;

public record Encaminhamento(
        int id,
        int inqueritoId,
        String orgaoDestinatario,
        String observacao,
        LocalDateTime dataEncaminhamento,
        int delegadoId) {
}
