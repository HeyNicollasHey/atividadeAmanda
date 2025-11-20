package com.example.atividadeTestesUnitarios.service;

import com.example.atividadeTestesUnitarios.model.Produto;
import com.example.atividadeTestesUnitarios.repository.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    public Produto salvar(Produto produto) {
        if(produto.getPreco() <= 0){
            System.out.println("preço tem que ser maior que 0");
        }else produtoRepository.save(produto);
        return produto;
    }

    public void delete(Long id){
        produtoRepository.deleteById(id);
    }

    public List<Produto> listarTodos(){
        return produtoRepository.findAll();
    }

    public Optional<Produto> buscarPorId(Long id){
        return produtoRepository.findById(id);
    }

    public Produto atualizar(Long id, Produto produto){
        Produto produtoAtualizar = buscarPorId(id).orElseThrow(() -> new RuntimeException("Produto nao encontrado"));
        produtoAtualizar.setNome(produto.getNome());
        produtoAtualizar.setPreco(produto.getPreco());
        produtoAtualizar.setQuantidade(produto.getQuantidade());
        produtoAtualizar.setCategoria(produto.getCategoria());

        return produtoRepository.save(produtoAtualizar);
    }
}
