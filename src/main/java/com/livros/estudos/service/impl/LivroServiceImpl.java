package com.livros.estudos.service.impl;

import java.util.List;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import com.livros.estudos.entity.Livro;
import com.livros.estudos.repository.LivroRepository;
import com.livros.estudos.service.LivroService;

@Service
public class LivroServiceImpl implements LivroService {
    private final LivroRepository livroRepository;

    public LivroServiceImpl(LivroRepository livroRepository) {
        this.livroRepository = livroRepository;
    }

    @Override
    public List<Livro> listaLivros() {
        return livroRepository.findAll();
    }

    @Override
    public Livro listaLivroUnico(long id) {
        return livroRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Livro não encontrado: " + id));
    }

    @Override
    public Livro salvaLivro(Livro livro) {
        return livroRepository.save(livro);
    }

    @Override
    public Livro atualizarLivro(Long id, Livro livroAtualizado) {
        Livro livro = this.listaLivroUnico(id);
        livro.setTitulo(livroAtualizado.getTitulo());
        return livroRepository.save(livro);
    }

    @Override
    public String excluirLivro(Long id) {
        if (!livroRepository.existsById(id)) {
            throw new EntityNotFoundException("Livro não encontrado: " + id);
        }
        livroRepository.deleteById(id);
        return "Livro excluído com sucesso: " + id;
    }


}
