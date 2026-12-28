package com.denuncias.model;

import java.time.LocalDateTime;

public record Diligencia(
        int id,
        int inqueritoId,
        String descricao,
        String local,
        LocalDateTime dataDiligencia,
        int registradoPor,
        LocalDateTime dataRegistro) {
}
