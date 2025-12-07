package model.dao;

import conexao.Conexao; //serve para conectar com meu banco
import java.sql.Connection; //mostra que minha conexão está ativa com meu banco
import java.sql.PreparedStatement; //serve para executar meus comandos sql
import java.sql.ResultSet; //guarda meus resultados do SELECT
import java.sql.SQLException; //serve para tratar erros do meu banco de dados
import java.sql.Timestamp; //serve para trabalha com data e hora no meu banco de dados
import java.util.ArrayList; //lista dinâmica para retornar minhas vendas
import javax.swing.JOptionPane;  //serve para mostrar minhas mensagens
import model.bean.Venda; //importa a classe venda para que eu possa trabalhar com ela

/*
Faz o crud das minhas vendas
*/
public class VendaDAO {
    
    public int create(Venda v) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        try {
            String query = "INSERT INTO vendas(id_cliente, id_funcionario, data_venda, valor_total, forma_pagamento, status) VALUES (?,?,?,?,?,?)";
            stmt = con.prepareStatement(query, PreparedStatement.RETURN_GENERATED_KEYS);
            stmt.setInt(1, v.getIdCliente());
            stmt.setInt(2, v.getIdFuncionario());
            stmt.setTimestamp(3, Timestamp.valueOf(v.getDataVenda()));
            stmt.setDouble(4, v.getValorTotal());
            stmt.setString(5, v.getFormaPagamento());
            stmt.setString(6, v.getStatus());
            
            stmt.executeUpdate();
            
            // Pegar o ID gerado
            rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                int idGerado = rs.getInt(1);
                JOptionPane.showMessageDialog(null, "Venda cadastrada com sucesso!");
                return idGerado;
            }
            
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao cadastrar Venda. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt, rs);
        }
        
        return -1;
    }
    
    public ArrayList<Venda> read() {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        ArrayList<Venda> listaVendas = new ArrayList();
        
        try {
            String query = "SELECT * FROM vendas ORDER BY data_venda DESC";
            stmt = con.prepareStatement(query);
            
            rs = stmt.executeQuery();
            
            while(rs.next()) {                
                Venda v = new Venda();
                v.setIdVenda(rs.getInt("id_venda"));
                v.setIdCliente(rs.getInt("id_cliente"));
                v.setIdFuncionario(rs.getInt("id_funcionario"));
                v.setDataVenda(rs.getTimestamp("data_venda").toLocalDateTime());
                v.setValorTotal(rs.getDouble("valor_total"));
                v.setFormaPagamento(rs.getString("forma_pagamento"));
                v.setStatus(rs.getString("status"));
                
                listaVendas.add(v);
            }
            
            return listaVendas;
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao consultar Vendas. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt, rs);
        }
        
        return null;
    }
    
    public Venda read(int id) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        try {
            String query = "SELECT * FROM vendas WHERE id_venda = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, id);
            
            rs = stmt.executeQuery();
            
            if(rs.next()) {
                Venda v = new Venda();
                v.setIdVenda(rs.getInt("id_venda"));
                v.setIdCliente(rs.getInt("id_cliente"));
                v.setIdFuncionario(rs.getInt("id_funcionario"));
                v.setDataVenda(rs.getTimestamp("data_venda").toLocalDateTime());
                v.setValorTotal(rs.getDouble("valor_total"));
                v.setFormaPagamento(rs.getString("forma_pagamento"));
                v.setStatus(rs.getString("status"));
                
                return v;
            }
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao buscar Venda. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt, rs);
        }
        
        return null;
    }
    
    public void update(Venda v) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try {
            String query = "UPDATE vendas SET id_cliente = ?, id_funcionario = ?, valor_total = ?, forma_pagamento = ?, status = ? WHERE id_venda = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, v.getIdCliente());
            stmt.setInt(2, v.getIdFuncionario());
            stmt.setDouble(3, v.getValorTotal());
            stmt.setString(4, v.getFormaPagamento());
            stmt.setString(5, v.getStatus());
            stmt.setInt(6, v.getIdVenda());
            
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Venda atualizada com sucesso!");            
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao atualizar Venda. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
    
    public void destroy(Venda v) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try {
            String query = "DELETE FROM vendas WHERE id_venda = ?";
            stmt = con.prepareStatement(query);            
            stmt.setInt(1, v.getIdVenda());
            
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Venda excluída com sucesso!");            
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao excluir Venda. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
}
