package br.com.fiap.ecocoleta.controller;

import br.com.fiap.ecocoleta.model.ColetaResiduo;
import br.com.fiap.ecocoleta.repository.ColetaResiduoRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

import jakarta.validation.Valid;
import br.com.fiap.ecocoleta.exception.RecursoNaoEncontradoException;

@RestController
@RequestMapping("/coletas-residuos")
public class ColetaResiduoController {

    private final ColetaResiduoRepository repository;

    public ColetaResiduoController(ColetaResiduoRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<ColetaResiduo> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ColetaResiduo buscarPorId(@PathVariable Long id) {

        return repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Coleta de resíduo não encontrada"));
    }

    @PostMapping
    public ColetaResiduo cadastrar(@Valid @RequestBody ColetaResiduo coletaResiduo) {
        return repository.save(coletaResiduo);
    }

    @PutMapping("/{id}")
    public ColetaResiduo atualizar(@PathVariable Long id,
                                   @Valid @RequestBody ColetaResiduo coletaAtualizada) {

        ColetaResiduo coletaExistente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Coleta não encontrada"));

        coletaExistente.setDataColeta(coletaAtualizada.getDataColeta());
        coletaExistente.setQuantidade(coletaAtualizada.getQuantidade());
        coletaExistente.setIdPontoColeta(coletaAtualizada.getIdPontoColeta());
        coletaExistente.setIdTipoResiduo(coletaAtualizada.getIdTipoResiduo());

        return repository.save(coletaExistente);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        repository.deleteById(id);
    }
}