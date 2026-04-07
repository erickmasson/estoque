package com.projeto.estoque.entities;

import com.projeto.estoque.entities.enums.MovementType;
import jakarta.persistence.*;

import java.sql.Timestamp;
import java.util.Objects;

@Entity
@Table(name = "tb_movimento_estoque")
public class Movement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Timestamp data_movimento;
    private Integer quantidade;
    private MovementType tipo_movimento;

    @ManyToOne
    @JoinColumn(name = "produto_id")
    private Product produto;

    public Movement() {
    }

    public Movement(Long id, Timestamp data_movimento, Integer quantidade, MovementType tipo_movimento, Product product) {
        this.id = id;
        this.data_movimento = data_movimento;
        this.quantidade = quantidade;
        this.tipo_movimento = tipo_movimento;
        this.produto = product;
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

    public Product getProduto() {
        return produto;
    }

    public void setProduto(Product produto) {
        this.produto = produto;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Movement that = (Movement) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
