package com.example.atividadeTestesUnitarios.controller;

import com.example.atividadeTestesUnitarios.model.Produto;
import com.example.atividadeTestesUnitarios.service.ProdutoService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest
public class ProdutoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ProdutoService produtoService;

    @Autowired
    private ObjectMapper objectMapper;

    private Produto produto;
    private Produto produto1;
    private List<Produto> produtos;

    @BeforeEach
    void setUp(){
        produto = new Produto(null,"Arroz",100.0,100,"alimentos");
        produto1 = new Produto(1L,"Arroz",100.0,100,"alimentos");

        produtos = Arrays.asList(
                new Produto(1L, "Pao", 100.0, 100, "alimentos"),
                new Produto(2L, "Leite", 100.0, 100, "alimentos"));
    }


    @Test
    void testeCriarProduto() throws Exception {

        when(produtoService.salvar(any(Produto.class))).thenReturn(produto1);

        mockMvc.perform(
                        MockMvcRequestBuilders.post("/produtos/salvar-produto").
                                contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(produto))
                ).andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nome").value("Arroz"));

        verify(produtoService).salvar(any(Produto.class));
    }

    @Test
    void testarListProdutos() throws Exception{

        when(produtoService.listarTodos()).thenReturn(produtos);

        mockMvc.perform(MockMvcRequestBuilders.get("/produtos/todas-os-produtos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].nome").value("Pao"))
                .andExpect(jsonPath("$[1].nome").value("Leite"));

        verify(produtoService).listarTodos();
    }

    @Test
    void testeBuscarPorId() throws Exception {

        when(produtoService.buscarPorId(1L)).thenReturn(Optional.of(produto1));

        mockMvc.perform(
                        MockMvcRequestBuilders.get("/produtos/1").
                                contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(produto1))
                ).andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nome").value("Arroz"));

        verify(produtoService).buscarPorId(1L);
    }


}
