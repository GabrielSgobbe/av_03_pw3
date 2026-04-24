package br.edu.ifsp.pw3.sgobbe.av_03.conserto;

public record ConsertoResumoDTO(
        Long id,
        String dataEntrada,
        String dataSaida,
        String nomeMecanico,
        String marcaVeiculo,
        String modeloVeiculo
) {
}
