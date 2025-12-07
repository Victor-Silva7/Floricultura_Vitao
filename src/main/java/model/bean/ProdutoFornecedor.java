/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.bean;

import java.util.Date;

/*
ProdutoaFornecedor representa a conexão do meu produto com o fornecedor
*/
public class ProdutoFornecedor {
    
    // Atributos (correspondem à tabela produto_fornecedor)
    private int idProdForn;
    private int idProduto;
    private int idFornecedor;
    private double precoFornecimento;
    private Date dataUltimaCompra;
    
    // Objetos relacionados 
    private Produto produto;
    private Fornecedor fornecedor;
    
    // Construtores
    public ProdutoFornecedor() {
    }

    public ProdutoFornecedor(int idProdForn, int idProduto, int idFornecedor, double precoFornecimento, Date dataUltimaCompra) {
        this.idProdForn = idProdForn;
        this.idProduto = idProduto;
        this.idFornecedor = idFornecedor;
        this.precoFornecimento = precoFornecimento;
        this.dataUltimaCompra = dataUltimaCompra;
    }

    // Getters e Setters
    public int getIdProdForn() {
        return idProdForn;
    }

    public void setIdProdForn(int idProdForn) {
        this.idProdForn = idProdForn;
    }

    public int getIdProduto() {
        return idProduto;
    }

    public void setIdProduto(int idProduto) {
        this.idProduto = idProduto;
    }

    public int getIdFornecedor() {
        return idFornecedor;
    }

    public void setIdFornecedor(int idFornecedor) {
        this.idFornecedor = idFornecedor;
    }

    public double getPrecoFornecimento() {
        return precoFornecimento;
    }

    public void setPrecoFornecimento(double precoFornecimento) {
        this.precoFornecimento = precoFornecimento;
    }

    public Date getDataUltimaCompra() {
        return dataUltimaCompra;
    }

    public void setDataUltimaCompra(Date dataUltimaCompra) {
        this.dataUltimaCompra = dataUltimaCompra;
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }

    public Fornecedor getFornecedor() {
        return fornecedor;
    }

    public void setFornecedor(Fornecedor fornecedor) {
        this.fornecedor = fornecedor;
    }

    @Override
    public String toString() {
        return "ProdutoFornecedor{" +
                "idProdForn=" + idProdForn +
                ", idProduto=" + idProduto +
                ", idFornecedor=" + idFornecedor +
                ", precoFornecimento=" + precoFornecimento +
                ", dataUltimaCompra=" + dataUltimaCompra +
                '}';
    }
}
