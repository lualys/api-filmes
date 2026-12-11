package br.edu.ifpi.projeto.controller;

import br.edu.ifpi.projeto.model.Filme;
import br.edu.ifpi.projeto.service.FilmeService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/filmes")
@CrossOrigin(origins = "http://localhost:5173")
public class FilmeController {

    private final FilmeService service;

    public FilmeController(FilmeService service) {
        this.service = service;
    }

    // RF01 - Cadastrar
    @PostMapping
    public ResponseEntity<Filme> cadastrar(
            @RequestBody Filme filme) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(service.cadastrar(filme));
    }

    // RF02 - Listar
    @GetMapping
    public List<Filme> listar() {
        return service.listar();
    }

    // RF03 - Buscar por ID
    @GetMapping("/{id}")
    public Filme buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    // RF04 - Atualizar
    @PutMapping("/{id}")
    public Filme atualizar(
            @PathVariable Long id,
            @RequestBody Filme filme) {

        return service.atualizar(id, filme);
    }

    // RF05 - Excluir
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(
            @PathVariable Long id) {

        service.excluir(id);

        return ResponseEntity.noContent().build();
    }

    // RF06 - Buscar por título
    @GetMapping("/buscar")
    public List<Filme> buscarPorTitulo(
            @RequestParam String titulo) {

        return service.buscarPorTitulo(titulo);
    }

    // Filtrar por gênero
    @GetMapping("/genero")
    public List<Filme> buscarPorGenero(
            @RequestParam String genero) {

        return service.buscarPorGenero(genero);
    }

    // Filmes assistidos
    @GetMapping("/assistidos")
    public List<Filme> listarAssistidos() {
        return service.listarAssistidos();
    }

    // Filmes não assistidos
    @GetMapping("/nao-assistidos")
    public List<Filme> listarNaoAssistidos() {
        return service.listarNaoAssistidos();
    }

    // Filtrar por avaliação
    @GetMapping("/avaliacao")
    public List<Filme> buscarPorAvaliacao(
            @RequestParam Double nota) {

        return service.buscarPorAvaliacao(nota);
    }

    // Quantidade de filmes
    @GetMapping("/quantidade")
    public long quantidade() {
        return service.quantidade();
    }
}