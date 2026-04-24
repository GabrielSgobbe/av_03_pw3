package br.edu.ifsp.pw3.sgobbe.av_03.conserto;

import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class Veiculo {
    @NotBlank
    private String marca;
    @NotBlank
    private String modelo;
    @NotBlank
    @Pattern(regexp = "\\d{4}")
    private String ano;

    private String cor;
}
