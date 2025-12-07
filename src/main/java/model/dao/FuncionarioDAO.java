package model.dao;

import conexao.Conexao; //serve para conectar com meu banco
import java.sql.Connection; //mostra que minha conexão está ativa com meu banco
import java.sql.PreparedStatement; //serve para executar meus comandos sql
import java.sql.ResultSet; //guarda meus resultados do SELECT
import java.sql.SQLException; //serve para tratar erros do meu banco de dados
import java.sql.Date; //serve para trabalhar com as datas no meu banco
import java.util.ArrayList; //lista dinâmica para retornar meus funcionários
import javax.swing.JOptionPane; //serve para mostrar minhas mensagens
import model.bean.Funcionario; //importa a classe funcionario para que eu possa trabalhar com ela

/*
FuncionarioDAO.java ele faz o CRUD dos meus funcionários
*/
public class FuncionarioDAO {
    
    public void create(Funcionario f) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try {
            String query = "INSERT INTO funcionarios(nome, cpf, cargo, salario, telefone, data_admissao) VALUES (?,?,?,?,?,?)";
            stmt = con.prepareStatement(query);
            stmt.setString(1, f.getNome());
            stmt.setString(2, f.getCpf());
            stmt.setString(3, f.getCargo());
            stmt.setDouble(4, f.getSalario());
            stmt.setString(5, f.getTelefone());
            stmt.setDate(6, Date.valueOf(f.getDataAdmissao()));
            
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Funcionário cadastrado com sucesso!");            
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao cadastrar Funcionário. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
    
    public ArrayList<Funcionario> read() {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        ArrayList<Funcionario> listaFuncionarios = new ArrayList();
        
        try {
            String query = "SELECT * FROM funcionarios ORDER BY id_funcionario ASC";
            stmt = con.prepareStatement(query);
            
            rs = stmt.executeQuery();
            
            while(rs.next()) {                
                Funcionario f = new Funcionario();
                f.setIdFuncionario(rs.getInt("id_funcionario"));
                f.setNome(rs.getString("nome"));
                f.setCpf(rs.getString("cpf"));
                f.setCargo(rs.getString("cargo"));
                f.setSalario(rs.getDouble("salario"));
                f.setTelefone(rs.getString("telefone"));
                f.setDataAdmissao(rs.getDate("data_admissao").toLocalDate());
                
                listaFuncionarios.add(f);
            }
            
            return listaFuncionarios;
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao consultar Funcionários. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt, rs);
        }
        
        return null;
    }
    
    public Funcionario read(int id) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        try {
            String query = "SELECT * FROM funcionarios WHERE id_funcionario = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, id);
            
            rs = stmt.executeQuery();
            
            if(rs.next()) {
                Funcionario f = new Funcionario();
                f.setIdFuncionario(rs.getInt("id_funcionario"));
                f.setNome(rs.getString("nome"));
                f.setCpf(rs.getString("cpf"));
                f.setCargo(rs.getString("cargo"));
                f.setSalario(rs.getDouble("salario"));
                f.setTelefone(rs.getString("telefone"));
                f.setDataAdmissao(rs.getDate("data_admissao").toLocalDate());
                
                return f;
            }
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao buscar Funcionário. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt, rs);
        }
        
        return null;
    }
    
    public void update(Funcionario f) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try {
            String query = "UPDATE funcionarios SET nome = ?, cpf = ?, cargo = ?, salario = ?, telefone = ? WHERE id_funcionario = ?";
            stmt = con.prepareStatement(query);
            stmt.setString(1, f.getNome());
            stmt.setString(2, f.getCpf());
            stmt.setString(3, f.getCargo());
            stmt.setDouble(4, f.getSalario());
            stmt.setString(5, f.getTelefone());
            stmt.setInt(6, f.getIdFuncionario());
            
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Funcionário atualizado com sucesso!");            
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao atualizar Funcionário. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
    
    public void destroy(Funcionario f) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try {
            String query = "DELETE FROM funcionarios WHERE id_funcionario = ?";
            stmt = con.prepareStatement(query);            
            stmt.setInt(1, f.getIdFuncionario());
            
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Funcionário excluído com sucesso!");            
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao excluir Funcionário. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
}