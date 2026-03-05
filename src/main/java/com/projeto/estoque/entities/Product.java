package com.projeto.estoque.entities;

import jakarta.persistence.*;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "tb_produto")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String descricao;
    private Integer quantidade_minima;
    private Timestamp data_cadastro;
    private Number valor;

    @OneToMany(mappedBy = "produto")
    private List<Transaction> transactionList = new ArrayList<>();

    public Product() {
    }

    public Product(Long id, String descricao, Integer quantidade_minima, Timestamp data_cadastro, Number valor, List<Transaction> transactionList) {
        this.id = id;
        this.descricao = descricao;
        this.quantidade_minima = quantidade_minima;
        this.data_cadastro = data_cadastro;
        this.valor = valor;
        this.transactionList = transactionList;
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

    public Timestamp getData_cadastro() {
        return data_cadastro;
    }

    public void setData_cadastro(Timestamp data_cadastro) {
        this.data_cadastro = data_cadastro;
    }

    public Number getValor() {
        return valor;
    }

    public void setValor(Number valor) {
        this.valor = valor;
    }

    public List<Transaction> getTransactionList() {
        return transactionList;
    }

    public void setTransactionList(List<Transaction> transactionList) {
        this.transactionList = transactionList;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return Objects.equals(id, product.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
