package com.denuncias.model;

import java.util.List;

public record Investigacao(
        InqueritoPolicial inquerito,
        BoletimOcorrencia boletim,
        PreRegistro preRegistro,
        List<Diligencia> diligencias,
        List<Prova> provas,
        RelatorioFinal relatorioFinal,
        Encaminhamento encaminhamento,
        List<Historico> historico) {
}
