package br.edu.ifsp.pw3.sgobbe.av_03.conserto;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.AttributeOverrides;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "conserto")
public class Conserto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "data_entrada")
    @Pattern(regexp = "\\d{2}/\\d{2}/\\d{4}")
    private String dataEntrada;

    @Column(name = "data_saida")
    @Pattern(regexp = "\\d{2}/\\d{2}/\\d{4}")
    private String dataSaida;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "nome", column = @Column(name = "mecanico_nome")),
            @AttributeOverride(name = "anosExperiencia", column = @Column(name = "mecanico_anos_experiencia"))
    })
    @Valid
    private Mecanico mecanico;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "marca", column = @Column(name = "veiculo_marca")),
            @AttributeOverride(name = "modelo", column = @Column(name = "veiculo_modelo")),
            @AttributeOverride(name = "ano", column = @Column(name = "veiculo_ano", length = 4)),
            @AttributeOverride(name = "cor", column = @Column(name = "cor", length = 50))
    })
    @Valid
    private Veiculo veiculo;

    @Column(name = "ativo")
    private Boolean ativo = true;

    @PrePersist
    void prePersist() {
        if (ativo == null) {
            ativo = true;
        }
    }

    public void excluir() {
        this.ativo = false;
    }

    public void atualizarInformacoes(DadosAtualizacaoConserto dados) {
        if (dados == null) {
            return;
        }

        if (dados.dataSaida() != null) {
            this.dataSaida = dados.dataSaida();
        }

        if (this.mecanico == null) {
            this.mecanico = new Mecanico();
        }

        if (dados.nomeMecanico() != null) {
            this.mecanico.setNome(dados.nomeMecanico());
        }
        if (dados.anosExperienciaMecanico() != null) {
            this.mecanico.setAnosExperiencia(dados.anosExperienciaMecanico());
        }
    }
}
