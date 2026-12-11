package br.edu.ifpi.projeto.repository;

import br.edu.ifpi.projeto.model.Filme;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FilmeRepository extends JpaRepository<Filme, Long> {

    List<Filme> findByTituloContainingIgnoreCase(String titulo);

    List<Filme> findByGeneroIgnoreCase(String genero);

    List<Filme> findByAssistidoTrue();

    List<Filme> findByAssistidoFalse();

    List<Filme> findByAvaliacaoGreaterThanEqual(Double avaliacao);
}