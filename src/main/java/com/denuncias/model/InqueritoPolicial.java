package com.denuncias.model;

import java.time.LocalDateTime;

public record InqueritoPolicial(
        int id,
        String numero,
        int boletimId,
        int delegadoId,
        int investigadorId,
        StatusInquerito status,
        LocalDateTime dataInstauracao,
        LocalDateTime dataEncerramento) {
}
