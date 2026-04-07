package com.projeto.estoque.dto;

import com.projeto.estoque.entities.Product;

import java.io.Serializable;

public class ProductDTO implements Serializable {
    private Long id;
    private String descricao;
    private Integer quantidade_minima;
    private Double valor;

    public ProductDTO() {
    }

    public ProductDTO(Product entity) {
        this.id = entity.getId();
        this.descricao = entity.getDescricao();
        this.quantidade_minima = entity.getQuantidade_minima();
        this.valor = entity.getValor();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Integer getQuantidade_minima() {
        return quantidade_minima;
    }

    public void setQuantidade_minima(Integer quantidade_minima) {
        this.quantidade_minima = quantidade_minima;
    }

    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }
}
