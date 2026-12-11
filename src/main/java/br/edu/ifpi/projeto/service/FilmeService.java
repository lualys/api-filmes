package br.edu.ifpi.projeto.service;

import br.edu.ifpi.projeto.model.Filme;
import br.edu.ifpi.projeto.repository.FilmeRepository;

import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class FilmeService {

    private final FilmeRepository repository;

    public FilmeService(FilmeRepository repository) {
        this.repository = repository;
    }

    // RF01 - Cadastrar filme
    public Filme cadastrar(Filme filme) {
        validar(filme);
        filme.setId(null);
        return repository.save(filme);
    }

    // RF02 - Listar filmes
    public List<Filme> listar() {
        return repository.findAll();
    }

    // RF03 - Buscar filme por ID
    public Filme buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Filme não encontrado"));
    }

    // RF04 - Atualizar filme
    public Filme atualizar(Long id, Filme dados) {

        Filme filme = buscarPorId(id);

        validar(dados);

        filme.setTitulo(dados.getTitulo());
        filme.setGenero(dados.getGenero());
        filme.setDiretor(dados.getDiretor());
        filme.setAnoLancamento(dados.getAnoLancamento());
        filme.setDuracao(dados.getDuracao());
        filme.setAvaliacao(dados.getAvaliacao());
        filme.setSinopse(dados.getSinopse());
        filme.setAssistido(dados.getAssistido());

        return repository.save(filme);
    }

    // RF05 - Excluir filme
    public void excluir(Long id) {
        Filme filme = buscarPorId(id);
        repository.delete(filme);
    }

    // RF06 - Buscar por título
    public List<Filme> buscarPorTitulo(String titulo) {
        return repository.findByTituloContainingIgnoreCase(titulo);
    }

    // Filtrar por gênero
    public List<Filme> buscarPorGenero(String genero) {
        return repository.findByGeneroIgnoreCase(genero);
    }

    // Listar filmes assistidos
    public List<Filme> listarAssistidos() {
        return repository.findByAssistidoTrue();
    }

    // Listar filmes não assistidos
    public List<Filme> listarNaoAssistidos() {
        return repository.findByAssistidoFalse();
    }

    // Filtrar por avaliação mínima
    public List<Filme> buscarPorAvaliacao(Double nota) {
        return repository.findByAvaliacaoGreaterThanEqual(nota);
    }

    // Contar filmes cadastrados
    public long quantidade() {
        return repository.count();
    }

    // Validar dados
    private void validar(Filme filme) {

        if (filme.getTitulo() == null ||
                filme.getTitulo().isBlank()) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "O título é obrigatório");
        }

        if (filme.getAvaliacao() != null &&
                (!Double.isFinite(filme.getAvaliacao()) ||
                filme.getAvaliacao() < 0 ||
                filme.getAvaliacao() > 10)) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "A avaliação deve estar entre 0 e 10");
        }

        if (filme.getDuracao() != null &&
                filme.getDuracao() <= 0) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "A duração deve ser maior que zero");
        }

        if (filme.getAnoLancamento() != null &&
                filme.getAnoLancamento() <= 0) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Ano de lançamento inválido");
        }

        if (filme.getAssistido() == null) {
            filme.setAssistido(false);
        }
    }
}