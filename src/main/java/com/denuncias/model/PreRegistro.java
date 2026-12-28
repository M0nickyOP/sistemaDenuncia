package com.denuncias.model;

import java.time.LocalDateTime;

public record PreRegistro(
        int id,
        String protocolo,
        int cidadaoId,
        String nome,
        String cpf,
        String estadoCivil,
        String genero,
        String profissao,
        String telefone,
        String tipoOcorrencia,
        String localDenuncia,
        LocalDateTime dataOcorrencia,
        String envolvidos,
        String descricao,
        StatusPreRegistro status,
        LocalDateTime dataCriacao,
        LocalDateTime dataAtualizacao) {

    public static PreRegistro novo(int cidadaoId, String nome, String cpf, String estadoCivil, String genero,
                                   String profissao, String telefone, String tipoOcorrencia, String localDenuncia,
                                   LocalDateTime dataOcorrencia, String envolvidos, String descricao) {
        return new PreRegistro(0, null, cidadaoId, nome, cpf, estadoCivil, genero, profissao, telefone,
                tipoOcorrencia, localDenuncia, dataOcorrencia, envolvidos, descricao,
                StatusPreRegistro.PENDENTE, null, null);
    }
}
