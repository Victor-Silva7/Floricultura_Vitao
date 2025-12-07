package model.dao;

import conexao.Conexao; //serve para conectar com meu banco
import java.sql.Connection; // mostra que minha conexão está ativa com meu banco
import java.sql.PreparedStatement; //serve para executar meus comandos sql
import java.sql.ResultSet; //guarda meus resultados do SELECT
import java.sql.SQLException; //serve para tratar erros do meu banco de dados
import java.util.ArrayList; //lista dinâmica para retornar meus itens das vendas realizadas
import javax.swing.JOptionPane; //serve para mostrar minhas mensagens
import model.bean.ItemVenda; // importa a classe itemvenda para que eu possa trabalhar com ela

/*
ItemVendaDAO.java gerencia os itens das vendas realizadas
*/
public class ItemVendaDAO {
    
    public void create(ItemVenda item) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try {
            String query = "INSERT INTO itens_venda(id_venda, id_produto, quantidade, preco_unitario, subtotal) VALUES (?,?,?,?,?)";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, item.getIdVenda());
            stmt.setInt(2, item.getIdProduto());
            stmt.setInt(3, item.getQuantidade());
            stmt.setDouble(4, item.getPrecoUnitario());
            stmt.setDouble(5, item.getSubtotal());
            
            stmt.executeUpdate();
            
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao cadastrar Item de Venda. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
    
    public ArrayList<ItemVenda> read() {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        ArrayList<ItemVenda> listaItens = new ArrayList();
        
        try {
            String query = "SELECT * FROM itens_venda ORDER BY id_venda";
            stmt = con.prepareStatement(query);
            
            rs = stmt.executeQuery();
            
            while(rs.next()) {                
                ItemVenda item = new ItemVenda();
                item.setIdItemVenda(rs.getInt("id_item_venda"));
                item.setIdVenda(rs.getInt("id_venda"));
                item.setIdProduto(rs.getInt("id_produto"));
                item.setQuantidade(rs.getInt("quantidade"));
                item.setPrecoUnitario(rs.getDouble("preco_unitario"));
                item.setSubtotal(rs.getDouble("subtotal"));
                
                listaItens.add(item);
            }
            
            return listaItens;
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao consultar Itens de Venda. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt, rs);
        }
        
        return null;
    }
    
    public ItemVenda read(int id) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        try {
            String query = "SELECT * FROM itens_venda WHERE id_item_venda = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, id);
            
            rs = stmt.executeQuery();
            
            if(rs.next()) {
                ItemVenda item = new ItemVenda();
                item.setIdItemVenda(rs.getInt("id_item_venda"));
                item.setIdVenda(rs.getInt("id_venda"));
                item.setIdProduto(rs.getInt("id_produto"));
                item.setQuantidade(rs.getInt("quantidade"));
                item.setPrecoUnitario(rs.getDouble("preco_unitario"));
                item.setSubtotal(rs.getDouble("subtotal"));
                
                return item;
            }
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao buscar Item de Venda. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt, rs);
        }
        
        return null;
    }
    
    public ArrayList<ItemVenda> readByVenda(int idVenda) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        ArrayList<ItemVenda> listaItens = new ArrayList();
        
        try {
            String query = "SELECT * FROM itens_venda WHERE id_venda = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, idVenda);
            
            rs = stmt.executeQuery();
            
            while(rs.next()) {                
                ItemVenda item = new ItemVenda();
                item.setIdItemVenda(rs.getInt("id_item_venda"));
                item.setIdVenda(rs.getInt("id_venda"));
                item.setIdProduto(rs.getInt("id_produto"));
                item.setQuantidade(rs.getInt("quantidade"));
                item.setPrecoUnitario(rs.getDouble("preco_unitario"));
                item.setSubtotal(rs.getDouble("subtotal"));
                
                listaItens.add(item);
            }
            
            return listaItens;
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao consultar Itens da Venda. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt, rs);
        }
        
        return null;
    }
    
    public void update(ItemVenda item) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try {
            String query = "UPDATE itens_venda SET id_produto = ?, quantidade = ?, preco_unitario = ?, subtotal = ? WHERE id_item_venda = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, item.getIdProduto());
            stmt.setInt(2, item.getQuantidade());
            stmt.setDouble(3, item.getPrecoUnitario());
            stmt.setDouble(4, item.getSubtotal());
            stmt.setInt(5, item.getIdItemVenda());
            
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Item de Venda atualizado com sucesso!");            
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao atualizar Item de Venda. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
    
    public void destroy(ItemVenda item) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try {
            String query = "DELETE FROM itens_venda WHERE id_item_venda = ?";
            stmt = con.prepareStatement(query);            
            stmt.setInt(1, item.getIdItemVenda());
            
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Item de Venda excluído com sucesso!");            
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao excluir Item de Venda. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
}
