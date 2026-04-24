package br.edu.ifsp.pw3.sgobbe.av_03.conserto;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/consertos")
@RequiredArgsConstructor
public class ConsertoController {

    private final ConsertoRepository consertoRepository;

    @PostMapping
    public ResponseEntity<Conserto> criar(@Valid @RequestBody Conserto conserto) {
        conserto.setAtivo(true);
        Conserto salvo = consertoRepository.save(conserto);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }

    @GetMapping
    public ResponseEntity<Page<Conserto>> listar(Pageable pageable) {
        return ResponseEntity.ok(consertoRepository.findAll(pageable));
    }

    @GetMapping("/resumo")
    public ResponseEntity<List<ConsertoResumoDTO>> resumo() {
        List<ConsertoResumoDTO> resultado = consertoRepository.findAllByAtivoTrue()
                .stream()
                .map(conserto -> new ConsertoResumoDTO(
                        conserto.getId(),
                        conserto.getDataEntrada(),
                        conserto.getDataSaida(),
                        conserto.getMecanico() == null ? null : conserto.getMecanico().getNome(),
                        conserto.getVeiculo() == null ? null : conserto.getVeiculo().getMarca(),
                        conserto.getVeiculo() == null ? null : conserto.getVeiculo().getModelo()
                ))
                .toList();
        return ResponseEntity.ok(resultado);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Conserto> buscarPorId(@PathVariable Long id) {
        Optional<Conserto> conserto = consertoRepository.findById(id);
        return conserto.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping
    public ResponseEntity<Conserto> atualizar(@Valid @RequestBody DadosAtualizacaoConserto dados) {
        Optional<Conserto> consertoOpt = consertoRepository.findById(dados.id());
        if (consertoOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Conserto conserto = consertoOpt.get();
        conserto.atualizarInformacoes(dados);
        Conserto salvo = consertoRepository.save(conserto);
        return ResponseEntity.ok(salvo);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        Optional<Conserto> consertoOpt = consertoRepository.findById(id);
        if (consertoOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Conserto conserto = consertoOpt.get();
        conserto.excluir();
        consertoRepository.save(conserto);
        return ResponseEntity.noContent().build();
    }
}
