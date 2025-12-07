package model.bean;

import java.time.LocalDateTime;

/*
Venda.java representa as vendas realizadas
*/
public class Venda {
    private int idVenda;
    private Cliente cliente; // Alexandre e Nicolas
    private Funcionario funcionario; // Demerson e Vitão
    private LocalDateTime dataVenda;
    private double valorTotal;
    private String formaPagamento; // Dinheiro, Cartão de Crédito, Débito e Pix
    private String status; // Pendente, Concluída, Cancelada

    // Construtores
    public Venda() {
    }

    public Venda(int idVenda, Cliente cliente, Funcionario funcionario) {
        this.idVenda = idVenda;
        this.cliente = cliente;
        this.funcionario = funcionario;
    }

    // Getters e Setters
    public int getIdVenda() {
        return idVenda;
    }

    public void setIdVenda(int idVenda) {
        this.idVenda = idVenda;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Funcionario getFuncionario() {
        return funcionario;
    }

    public void setFuncionario(Funcionario funcionario) {
        this.funcionario = funcionario;
    }

    public LocalDateTime getDataVenda() {
        return dataVenda;
    }

    public void setDataVenda(LocalDateTime dataVenda) {
        this.dataVenda = dataVenda;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(double valorTotal) {
        this.valorTotal = valorTotal;
    }

    public String getFormaPagamento() {
        return formaPagamento;
    }

    public void setFormaPagamento(String formaPagamento) {
        this.formaPagamento = formaPagamento;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    
    /*
    Métodos de auxilio para trabalhar com ids (usados pelos daos)
    */
    public int getIdCliente() {
        return cliente != null ? cliente.getIdCliente() : 0;
    }

    public void setIdCliente(int idCliente) {
        if (this.cliente == null) {
            this.cliente = new Cliente();
        }
        this.cliente.setIdCliente(idCliente);
    }

    public int getIdFuncionario() {
        return funcionario != null ? funcionario.getIdFuncionario() : 0;
    }

    public void setIdFuncionario(int idFuncionario) {
        if (this.funcionario == null) {
            this.funcionario = new Funcionario();
        }
        this.funcionario.setIdFuncionario(idFuncionario);
    }

    @Override
    public String toString() {
        return "Venda #" + this.idVenda;
    }
}