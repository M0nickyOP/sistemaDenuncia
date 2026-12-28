package com.denuncias.model;

import java.time.LocalDateTime;

public record Historico(
        int id,
        int usuarioId,
        String usuarioNome,
        String acao,
        String detalhe,
        Integer preRegistroId,
        Integer boletimId,
        Integer inqueritoId,
        LocalDateTime dataHora) {
}
