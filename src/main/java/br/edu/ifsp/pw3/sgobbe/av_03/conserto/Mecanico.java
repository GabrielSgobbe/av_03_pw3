package br.edu.ifsp.pw3.sgobbe.av_03.conserto;

import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class Mecanico {
    @NotBlank
    private String nome;
    private Integer anosExperiencia;
}
