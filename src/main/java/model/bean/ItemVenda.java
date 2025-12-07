package model.bean;

/*
ItemVenda.java serve para representar os vários produtos de uma compra
*/
public class ItemVenda {
    private int idItemVenda;
    private Venda venda;
    private Produto produto; // Girassol, NPK, Terra Vegetal, Vaso Filtrado e Enxada
    private int quantidade;
    private double precoUnitario;
    private double subtotal;

    // Construtores
    public ItemVenda() {
    }

    public ItemVenda(Venda venda, Produto produto, int quantidade) {
        this.venda = venda;
        this.produto = produto;
        this.quantidade = quantidade;
        this.precoUnitario = produto.getPrecoVenda();
        calcularSubtotal();
    }

    // Getters e Setters
    public int getIdItemVenda() {
        return idItemVenda;
    }

    public void setIdItemVenda(int idItemVenda) {
        this.idItemVenda = idItemVenda;
    }

    public Venda getVenda() {
        return venda;
    }

    public void setVenda(Venda venda) {
        this.venda = venda;
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
        calcularSubtotal();
    }

    public double getPrecoUnitario() {
        return precoUnitario;
    }

    public void setPrecoUnitario(double precoUnitario) {
        this.precoUnitario = precoUnitario;
        calcularSubtotal();
    }

    public double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
    }

    /*
    Serve para meu calculo automatico do subtotal (quantidade * preço unitário)
    */
    public void calcularSubtotal() {
        this.subtotal = this.quantidade * this.precoUnitario;
    }
    
    /*
    Métodos auxiliares para trabalhar com ids (usados pelos meus daos)
    */
    public int getIdVenda() {
        return venda != null ? venda.getIdVenda() : 0;
    }

    public void setIdVenda(int idVenda) {
        if (this.venda == null) {
            this.venda = new Venda();
        }
        this.venda.setIdVenda(idVenda);
    }

    public int getIdProduto() {
        return produto != null ? produto.getIdProduto() : 0;
    }

    public void setIdProduto(int idProduto) {
        if (this.produto == null) {
            this.produto = new Produto();
        }
        this.produto.setIdProduto(idProduto);
    }

    @Override
    public String toString() {
        return produto != null ? produto.getNome() + " (Qtd: " + quantidade + ")" : "Item de venda";
    }
}