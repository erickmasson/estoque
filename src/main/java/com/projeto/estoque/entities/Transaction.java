package com.projeto.estoque.entities;

import jakarta.persistence.*;

import java.sql.Timestamp;
import java.util.Objects;

@Entity
@Table(name = "tb_movimento_estoque")
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    //private Integer produto;
    private Timestamp data_movimento;
    private Number quantidade;
    private String tipo_movimento;

    @ManyToOne
    @JoinColumn(name = "produto_id")
    private Product produto;

    public Transaction() {
    }

    public Transaction(Long id, Timestamp data_movimento, Number quantidade, String tipo_movimento, Product product) {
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

    public Number getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Number quantidade) {
        this.quantidade = quantidade;
    }

    public String getTipo_movimento() {
        return tipo_movimento;
    }

    public void setTipo_movimento(String tipo_movimento) {
        this.tipo_movimento = tipo_movimento;
    }

    public Product getProduto() {
        return produto;
    }

    public void setProduto(Product product) {
        this.produto = product;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Transaction that = (Transaction) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
