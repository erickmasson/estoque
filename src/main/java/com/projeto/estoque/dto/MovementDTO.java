package com.projeto.estoque.dto;

import com.projeto.estoque.entities.Movement;
import com.projeto.estoque.entities.enums.MovementType;

import java.io.Serializable;
import java.sql.Timestamp;

public class MovementDTO implements Serializable {
    private Long id;
    private Timestamp data_movimento;
    private Integer quantidade;
    private MovementType tipo_movimento;
    private Long produtoId;

    public MovementDTO() {
    }

    public MovementDTO(Movement entity) {
        this.id = entity.getId();
        this.data_movimento = entity.getData_movimento();
        this.quantidade = entity.getQuantidade();
        this.tipo_movimento = entity.getTipo_movimento();
        this.produtoId = entity.getProduto().getId();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Timestamp getData_movimento() {
        return data_movimento;
    }

    public void setData_movimento(Timestamp data_movimento) {
        this.data_movimento = data_movimento;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

    public MovementType getTipo_movimento() {
        return tipo_movimento;
    }

    public void setTipo_movimento(MovementType tipo_movimento) {
        this.tipo_movimento = tipo_movimento;
    }

    public Long getProdutoId() {
        return produtoId;
    }

    public void setProdutoId(Long produtoId) {
        this.produtoId = produtoId;
    }
}
