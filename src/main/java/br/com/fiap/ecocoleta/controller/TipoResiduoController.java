package br.com.fiap.ecocoleta.controller;

import br.com.fiap.ecocoleta.model.TipoResiduo;
import br.com.fiap.ecocoleta.repository.TipoResiduoRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

import jakarta.validation.Valid;
import br.com.fiap.ecocoleta.exception.RecursoNaoEncontradoException;

@RestController
@RequestMapping("/tipos-residuos")
public class TipoResiduoController {

    private final TipoResiduoRepository repository;

    public TipoResiduoController(TipoResiduoRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<TipoResiduo> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public TipoResiduo buscarPorId(@PathVariable Long id) {

        return repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Tipo de resíduo não encontrado"));
    }

    @PostMapping
    public TipoResiduo cadastrar(@Valid @RequestBody TipoResiduo tipoResiduo) {
        return repository.save(tipoResiduo);
    }

    @PutMapping("/{id}")
    public TipoResiduo atualizar(@PathVariable Long id,
                                 @Valid @RequestBody TipoResiduo tipoResiduoAtualizado) {

        TipoResiduo tipoResiduoExistente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tipo de resíduo não encontrado"));

        tipoResiduoExistente.setNomeTipo(tipoResiduoAtualizado.getNomeTipo());
        tipoResiduoExistente.setDescricao(tipoResiduoAtualizado.getDescricao());
        tipoResiduoExistente.setReciclavel(tipoResiduoAtualizado.getReciclavel());

        return repository.save(tipoResiduoExistente);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        repository.deleteById(id);
    }
}