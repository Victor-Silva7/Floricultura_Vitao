package model.bean;

/*
Fornecedor.java é a representação de um fornecedor da minha floricultura
*/
public class Fornecedor {
    private int idFornecedor;
    private String nomeEmpresa; //Flora Distribuidora LTDA e Verde Vida Fornecimentos
    private String cnpj;
    private String telefone;
    private String email;
    private String endereco;
    private String contato;

    // Construtores
    public Fornecedor() {
    }

    public Fornecedor(int idFornecedor, String nomeEmpresa, String cnpj) {
        this.idFornecedor = idFornecedor;
        this.nomeEmpresa = nomeEmpresa;
        this.cnpj = cnpj;
    }

    // Getters e Setters
    public int getIdFornecedor() {
        return idFornecedor;
    }

    public void setIdFornecedor(int idFornecedor) {
        this.idFornecedor = idFornecedor;
    }

    public String getNomeEmpresa() {
        return nomeEmpresa;
    }

    public void setNomeEmpresa(String nomeEmpresa) {
        this.nomeEmpresa = nomeEmpresa;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getContato() {
        return contato;
    }

    public void setContato(String contato) {
        this.contato = contato;
    }

    @Override
    public String toString() {
        return this.nomeEmpresa; 
    }
}