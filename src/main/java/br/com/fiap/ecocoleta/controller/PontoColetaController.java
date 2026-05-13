package br.com.fiap.ecocoleta.controller;

import br.com.fiap.ecocoleta.model.PontoColeta;
import br.com.fiap.ecocoleta.repository.PontoColetaRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

import jakarta.validation.Valid;
import br.com.fiap.ecocoleta.exception.RecursoNaoEncontradoException;

@RestController
@RequestMapping("/pontos-coleta")
public class PontoColetaController {

    private final PontoColetaRepository repository;

    public PontoColetaController(PontoColetaRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<PontoColeta> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public PontoColeta buscarPorId(@PathVariable Long id) {

        return repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Ponto de coleta não encontrado"));
    }

    @PostMapping
    public PontoColeta cadastrar(@Valid @RequestBody PontoColeta pontoColeta) {
        return repository.save(pontoColeta);
    }

    @PutMapping("/{id}")
    public PontoColeta atualizar(@PathVariable Long id,
                                 @Valid @RequestBody PontoColeta pontoColetaAtualizado) {

        PontoColeta pontoColetaExistente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ponto de coleta não encontrado"));

        pontoColetaExistente.setNomePonto(pontoColetaAtualizado.getNomePonto());
        pontoColetaExistente.setLocalizacao(pontoColetaAtualizado.getLocalizacao());
        pontoColetaExistente.setCapacidadeMaxima(pontoColetaAtualizado.getCapacidadeMaxima());
        pontoColetaExistente.setStatusPonto(pontoColetaAtualizado.getStatusPonto());

        return repository.save(pontoColetaExistente);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        repository.deleteById(id);
    }
}