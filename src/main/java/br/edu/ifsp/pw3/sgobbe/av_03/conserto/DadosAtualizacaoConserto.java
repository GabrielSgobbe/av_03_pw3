package br.edu.ifsp.pw3.sgobbe.av_03.conserto;

import jakarta.validation.constraints.NotNull;

public record DadosAtualizacaoConserto(
        @NotNull Long id,
        String dataSaida,
        String nomeMecanico,
        Integer anosExperienciaMecanico
) {
}

