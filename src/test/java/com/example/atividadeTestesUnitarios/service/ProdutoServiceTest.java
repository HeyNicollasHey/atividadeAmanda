package com.example.atividadeTestesUnitarios.service;

import com.example.atividadeTestesUnitarios.model.Produto;
import com.example.atividadeTestesUnitarios.repository.ProdutoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ProdutoServiceTest {

    @Mock
    private ProdutoRepository produtoRepository;

    @InjectMocks
    private ProdutoService produtoService;

    private Produto produto;

    private List<Produto> produtos;

    @BeforeEach
    void setUp(){
        produto = new Produto(1L,"Arroz",100.0,100,"alimentos");

       produtos = Arrays.asList(
                new Produto(1L, "Pao", 100.0, 100, "alimentos"),
                new Produto(2L, "Leite", 100.0, 100, "alimentos"));
    }

    @Test
    void testarSalvar() {

        when(produtoRepository.save(produto)).thenReturn(
                new Produto(1L, "Arroz", 100.0, 100, "alimentos")
        );

        Produto resultado = produtoService.salvar(produto);

        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
        assertEquals("Arroz", resultado.getNome());

        verify(produtoRepository).save(produto);
    }

    @Test
    void testarBuscaPorId(){

        when(produtoRepository.findById(1L)).thenReturn(Optional.of(produto));

        Optional<Produto> resultado = produtoService.buscarPorId(1L);

        assertTrue(resultado.isPresent());
        assertEquals("Arroz", resultado.get().getNome());

        verify(produtoRepository).findById(anyLong());
    }

    @Test
    void testarListarTodos(){

        when(produtoRepository.findAll()).thenReturn(produtos);

        List<Produto> resultado = produtoService.listarTodos();

        assertEquals("Pao", resultado.get(0).getNome());
        assertEquals("Leite", resultado.get(1).getNome());

        verify(produtoRepository).findAll();
    }

    @Test
    void testarDeletar(){
        produtoService.delete(produto.getId());
        verify(produtoRepository).deleteById(produto.getId());
    }
}
