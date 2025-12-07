package model.dao;

import conexao.Conexao; //serve para conectar com meu banco
import java.sql.Connection; //mostra que minha conexão está ativa com meu banco
import java.sql.PreparedStatement; //serve para executar meus comandos sql
import java.sql.ResultSet; //guarda meus resultados do SELECT
import java.sql.SQLException; //serve para tratar erros do meu banco de dados
import java.sql.Date; //serve para trabalhar com as datas no meu banco
import java.util.ArrayList; //lista dinâmica para retornar meus produtos
import javax.swing.JOptionPane; //serve para mostrar minhas mensagens
import model.bean.Produto; //importa a classe produto para que eu possa trabalhar com ela

/*
ProdutoDAO.java faz meu crud de produtos e meu controle de estoque
*/
public class ProdutoDAO {
    
    public void create(Produto p) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try {
            String query = "INSERT INTO produtos(nome, descricao, categoria, preco_venda, estoque, unidade_medida, data_cadastro) VALUES (?,?,?,?,?,?,?)";
            stmt = con.prepareStatement(query);
            stmt.setString(1, p.getNome());
            stmt.setString(2, p.getDescricao());
            stmt.setString(3, p.getCategoria());
            stmt.setDouble(4, p.getPrecoVenda());
            stmt.setInt(5, p.getEstoque());
            stmt.setString(6, p.getUnidadeMedida());
            stmt.setDate(7, Date.valueOf(p.getDataCadastro()));
            
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Produto cadastrado com sucesso!");            
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao cadastrar Produto. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
    
    public ArrayList<Produto> read() {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        ArrayList<Produto> listaProdutos = new ArrayList();
        
        try {
            String query = "SELECT * FROM produtos ORDER BY id_produto ASC";
            stmt = con.prepareStatement(query);
            
            rs = stmt.executeQuery();
            
            while(rs.next()) {                
                Produto p = new Produto();
                p.setIdProduto(rs.getInt("id_produto"));
                p.setNome(rs.getString("nome"));
                p.setDescricao(rs.getString("descricao"));
                p.setCategoria(rs.getString("categoria"));
                p.setPrecoVenda(rs.getDouble("preco_venda"));
                p.setEstoque(rs.getInt("estoque"));
                p.setUnidadeMedida(rs.getString("unidade_medida"));
                p.setDataCadastro(rs.getDate("data_cadastro").toLocalDate());
                
                listaProdutos.add(p);
            }
            
            return listaProdutos;
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao consultar Produtos. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt, rs);
        }
        
        return null;
    }
    
    public Produto read(int id) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        try {
            String query = "SELECT * FROM produtos WHERE id_produto = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, id);
            
            rs = stmt.executeQuery();
            
            if(rs.next()) {
                Produto p = new Produto();
                p.setIdProduto(rs.getInt("id_produto"));
                p.setNome(rs.getString("nome"));
                p.setDescricao(rs.getString("descricao"));
                p.setCategoria(rs.getString("categoria"));
                p.setPrecoVenda(rs.getDouble("preco_venda"));
                p.setEstoque(rs.getInt("estoque"));
                p.setUnidadeMedida(rs.getString("unidade_medida"));
                p.setDataCadastro(rs.getDate("data_cadastro").toLocalDate());
                
                return p;
            }
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao buscar Produto. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt, rs);
        }
        
        return null;
    }
    
    public void update(Produto p) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try {
            String query = "UPDATE produtos SET nome = ?, descricao = ?, categoria = ?, preco_venda = ?, estoque = ?, unidade_medida = ? WHERE id_produto = ?";
            stmt = con.prepareStatement(query);
            stmt.setString(1, p.getNome());
            stmt.setString(2, p.getDescricao());
            stmt.setString(3, p.getCategoria());
            stmt.setDouble(4, p.getPrecoVenda());
            stmt.setInt(5, p.getEstoque());
            stmt.setString(6, p.getUnidadeMedida());
            stmt.setInt(7, p.getIdProduto());
            
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Produto atualizado com sucesso!");            
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao atualizar Produto. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
    
    public void destroy(Produto p) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try {
            String query = "DELETE FROM produtos WHERE id_produto = ?";
            stmt = con.prepareStatement(query);            
            stmt.setInt(1, p.getIdProduto());
            
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Produto excluído com sucesso!");            
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao excluir Produto. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
    
    public void atualizarEstoque(int idProduto, int quantidade) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try {
            String query = "UPDATE produtos SET estoque = estoque - ? WHERE id_produto = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, quantidade);
            stmt.setInt(2, idProduto);
            
            stmt.executeUpdate();
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao atualizar estoque. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
}