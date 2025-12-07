/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.dao;

import conexao.Conexao; //importa minha gerencia com a conexão com meu banco
import model.bean.ProdutoFornecedor; //importa a classe produtofornecedor para que eu possa trabalhar com ela
import model.bean.Produto; //importa a classe produto para que eu possa trabalhar com ela
import model.bean.Fornecedor; //importa a classe fornecedor para que eu possa trabalhar com ela
import java.sql.Connection; //mostra que minha conexão está ativa com meu banco
import java.sql.PreparedStatement; //serve para executar meus comenados do sql
import java.sql.ResultSet; //guarda quando eu realizo uma consulta SELECT 
import java.sql.SQLException; //serve para tratar meus erros que possa vir a acontecer com meu banco
import java.util.ArrayList; //lista dinâmica para retornar as minhas multiplas associações

/*
ProdutoFornecedorDAO.java faz o crud da relação de produto com o meu fornecedor
*/
public class ProdutoFornecedorDAO {
    
    private Connection con = null;
    
    public ProdutoFornecedorDAO() {
        con = Conexao.getConexao();
    }
    
    public boolean create(ProdutoFornecedor pf) {
        String sql = "INSERT INTO produto_fornecedor (id_produto, id_fornecedor, preco_fornecimento, data_ultima_compra) VALUES (?, ?, ?, ?)";
        PreparedStatement stmt = null;
        
        try {
            stmt = con.prepareStatement(sql);
            stmt.setInt(1, pf.getIdProduto());
            stmt.setInt(2, pf.getIdFornecedor());
            stmt.setDouble(3, pf.getPrecoFornecimento());
            stmt.setDate(4, new java.sql.Date(pf.getDataUltimaCompra().getTime()));
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("Erro ao criar ProdutoFornecedor: " + e.getMessage());
            return false;
        } finally {
            try {
                if (stmt != null) stmt.close();
            } catch (SQLException e) {
                System.err.println("Erro ao fechar PreparedStatement: " + e.getMessage());
            }
        }
    }
    
    public ArrayList<ProdutoFornecedor> read() {
        String sql = "SELECT * FROM produto_fornecedor ORDER BY id_prod_forn ASC";
        PreparedStatement stmt = null;
        ResultSet rs = null;
        ArrayList<ProdutoFornecedor> lista = new ArrayList<>();
        
        try {
            stmt = con.prepareStatement(sql);
            rs = stmt.executeQuery();
            
            while (rs.next()) {
                ProdutoFornecedor pf = new ProdutoFornecedor();
                pf.setIdProdForn(rs.getInt("id_prod_forn"));
                pf.setIdProduto(rs.getInt("id_produto"));
                pf.setIdFornecedor(rs.getInt("id_fornecedor"));
                pf.setPrecoFornecimento(rs.getDouble("preco_fornecimento"));
                pf.setDataUltimaCompra(rs.getDate("data_ultima_compra"));
                lista.add(pf);
            }
        } catch (SQLException e) {
            System.err.println("Erro ao listar ProdutoFornecedor: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
            } catch (SQLException e) {
                System.err.println("Erro ao fechar recursos: " + e.getMessage());
            }
        }
        return lista;
    }
    
    public ArrayList<ProdutoFornecedor> readWithDetails() {
        String sql = "SELECT pf.*, p.nome as produto_nome, p.preco_venda, " +
                     "f.nome_empresa, f.cnpj " +
                     "FROM produto_fornecedor pf " +
                     "INNER JOIN produtos p ON pf.id_produto = p.id_produto " +
                     "INNER JOIN fornecedores f ON pf.id_fornecedor = f.id_fornecedor " +
                     "ORDER BY pf.id_prod_forn ASC";
        PreparedStatement stmt = null;
        ResultSet rs = null;
        ArrayList<ProdutoFornecedor> lista = new ArrayList<>();
        
        try {
            stmt = con.prepareStatement(sql);
            rs = stmt.executeQuery();
            
            while (rs.next()) {
                ProdutoFornecedor pf = new ProdutoFornecedor();
                pf.setIdProdForn(rs.getInt("id_prod_forn"));
                pf.setIdProduto(rs.getInt("id_produto"));
                pf.setIdFornecedor(rs.getInt("id_fornecedor"));
                pf.setPrecoFornecimento(rs.getDouble("preco_fornecimento"));
                pf.setDataUltimaCompra(rs.getDate("data_ultima_compra"));
                
                // Criar objetos Produto e Fornecedor
                Produto produto = new Produto();
                produto.setIdProduto(rs.getInt("id_produto"));
                produto.setNome(rs.getString("produto_nome"));
                produto.setPrecoVenda(rs.getDouble("preco_venda"));
                pf.setProduto(produto);
                
                Fornecedor fornecedor = new Fornecedor();
                fornecedor.setIdFornecedor(rs.getInt("id_fornecedor"));
                fornecedor.setNomeEmpresa(rs.getString("nome_empresa"));
                fornecedor.setCnpj(rs.getString("cnpj"));
                pf.setFornecedor(fornecedor);
                
                lista.add(pf);
            }
        } catch (SQLException e) {
            System.err.println("Erro ao listar ProdutoFornecedor com detalhes: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
            } catch (SQLException e) {
                System.err.println("Erro ao fechar recursos: " + e.getMessage());
            }
        }
        return lista;
    }
    
    public ArrayList<Fornecedor> getFornecedoresByProduto(int idProduto) {
        String sql = "SELECT f.* FROM fornecedores f " +
                     "INNER JOIN produto_fornecedor pf ON f.id_fornecedor = pf.id_fornecedor " +
                     "WHERE pf.id_produto = ? " +
                     "ORDER BY f.nome_empresa ASC";
        PreparedStatement stmt = null;
        ResultSet rs = null;
        ArrayList<Fornecedor> lista = new ArrayList<>();
        
        try {
            stmt = con.prepareStatement(sql);
            stmt.setInt(1, idProduto);
            rs = stmt.executeQuery();
            
            while (rs.next()) {
                Fornecedor f = new Fornecedor();
                f.setIdFornecedor(rs.getInt("id_fornecedor"));
                f.setNomeEmpresa(rs.getString("nome_empresa"));
                f.setCnpj(rs.getString("cnpj"));
                f.setTelefone(rs.getString("telefone"));
                f.setEmail(rs.getString("email"));
                f.setEndereco(rs.getString("endereco"));
                f.setContato(rs.getString("contato"));
                lista.add(f);
            }
        } catch (SQLException e) {
            System.err.println("Erro ao buscar fornecedores do produto: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
            } catch (SQLException e) {
                System.err.println("Erro ao fechar recursos: " + e.getMessage());
            }
        }
        return lista;
    }
    
    public ArrayList<Produto> getProdutosByFornecedor(int idFornecedor) {
        String sql = "SELECT p.* FROM produtos p " +
                     "INNER JOIN produto_fornecedor pf ON p.id_produto = pf.id_produto " +
                     "WHERE pf.id_fornecedor = ? " +
                     "ORDER BY p.nome ASC";
        PreparedStatement stmt = null;
        ResultSet rs = null;
        ArrayList<Produto> lista = new ArrayList<>();
        
        try {
            stmt = con.prepareStatement(sql);
            stmt.setInt(1, idFornecedor);
            rs = stmt.executeQuery();
            
            while (rs.next()) {
                Produto p = new Produto();
                p.setIdProduto(rs.getInt("id_produto"));
                p.setNome(rs.getString("nome"));
                p.setDescricao(rs.getString("descricao"));
                p.setCategoria(rs.getString("categoria"));
                p.setPrecoVenda(rs.getDouble("preco_venda"));
                p.setEstoque(rs.getInt("estoque"));
                p.setUnidadeMedida(rs.getString("unidade_medida"));
                java.sql.Date sqlDate = rs.getDate("data_cadastro");
                if (sqlDate != null) {
                    p.setDataCadastro(sqlDate.toLocalDate());
                }
                lista.add(p);
            }
        } catch (SQLException e) {
            System.err.println("Erro ao buscar produtos do fornecedor: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
            } catch (SQLException e) {
                System.err.println("Erro ao fechar recursos: " + e.getMessage());
            }
        }
        return lista;
    }
    
    public boolean update(ProdutoFornecedor pf) {
        String sql = "UPDATE produto_fornecedor SET id_produto = ?, id_fornecedor = ?, " +
                     "preco_fornecimento = ?, data_ultima_compra = ? WHERE id_prod_forn = ?";
        PreparedStatement stmt = null;
        
        try {
            stmt = con.prepareStatement(sql);
            stmt.setInt(1, pf.getIdProduto());
            stmt.setInt(2, pf.getIdFornecedor());
            stmt.setDouble(3, pf.getPrecoFornecimento());
            stmt.setDate(4, new java.sql.Date(pf.getDataUltimaCompra().getTime()));
            stmt.setInt(5, pf.getIdProdForn());
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("Erro ao atualizar ProdutoFornecedor: " + e.getMessage());
            return false;
        } finally {
            try {
                if (stmt != null) stmt.close();
            } catch (SQLException e) {
                System.err.println("Erro ao fechar PreparedStatement: " + e.getMessage());
            }
        }
    }
    
    public boolean delete(int idProdForn) {
        String sql = "DELETE FROM produto_fornecedor WHERE id_prod_forn = ?";
        PreparedStatement stmt = null;
        
        try {
            stmt = con.prepareStatement(sql);
            stmt.setInt(1, idProdForn);
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("Erro ao deletar ProdutoFornecedor: " + e.getMessage());
            return false;
        } finally {
            try {
                if (stmt != null) stmt.close();
            } catch (SQLException e) {
                System.err.println("Erro ao fechar PreparedStatement: " + e.getMessage());
            }
        }
    }
    
    public boolean exists(int idProduto, int idFornecedor) {
        String sql = "SELECT COUNT(*) as total FROM produto_fornecedor " +
                     "WHERE id_produto = ? AND id_fornecedor = ?";
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        try {
            stmt = con.prepareStatement(sql);
            stmt.setInt(1, idProduto);
            stmt.setInt(2, idFornecedor);
            rs = stmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt("total") > 0;
            }
        } catch (SQLException e) {
            System.err.println("Erro ao verificar existência: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
            } catch (SQLException e) {
                System.err.println("Erro ao fechar recursos: " + e.getMessage());
            }
        }
        return false;
    }
}
