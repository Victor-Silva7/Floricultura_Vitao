package model.bean;

import java.time.LocalDate;

/*
Produto.java serve para representar meus produtos como girassol, enxada ou outros
*/
public class Produto {
    private int idProduto;
    private String nome; // Girassol, NPK, Terra Vegetal, Vaso Filtrado e Enxada
    private String descricao;
    private String categoria; // Plantas, Fertilizantes, Terra Vegetal, Vasos, Acessórios
    private double precoVenda;
    private int estoque;
    private String unidadeMedida; // Unidade, Kg, Litro, Pacote
    private LocalDate dataCadastro;

    // Construtores
    public Produto() {
    }

    public Produto(int idProduto, String nome, double precoVenda) {
        this.idProduto = idProduto;
        this.nome = nome;
        this.precoVenda = precoVenda;
    }

    // Getters e Setters
    public int getIdProduto() {
        return idProduto;
    }

    public void setIdProduto(int idProduto) {
        this.idProduto = idProduto;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public double getPrecoVenda() {
        return precoVenda;
    }

    public void setPrecoVenda(double precoVenda) {
        this.precoVenda = precoVenda;
    }

    public int getEstoque() {
        return estoque;
    }

    public void setEstoque(int estoque) {
        this.estoque = estoque;
    }

    public String getUnidadeMedida() {
        return unidadeMedida;
    }

    public void setUnidadeMedida(String unidadeMedida) {
        this.unidadeMedida = unidadeMedida;
    }

    public LocalDate getDataCadastro() {
        return dataCadastro;
    }

    public void setDataCadastro(LocalDate dataCadastro) {
        this.dataCadastro = dataCadastro;
    }

    @Override
    public String toString() {
        return this.nome; 
    }
}