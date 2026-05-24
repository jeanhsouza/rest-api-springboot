package com.livros.estudos.service;

import java.util.List;
import com.livros.estudos.entity.Livro;

public interface LivroService {
    List<Livro> listaLivros();

    Livro listaLivroUnico(long id);

    Livro salvaLivro(Livro livro);

    String excluirLivro(Long id);

    Livro atualizarLivro(Long id, Livro livro);

}