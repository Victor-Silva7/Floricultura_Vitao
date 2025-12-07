package model.dao;

import conexao.Conexao; //serve para conectar com meu banco de dados
import java.sql.Connection; //serve para mostrar a conexão ativa com meu banco
import java.sql.PreparedStatement; //serve para eu executar meus comandos do sql
import java.sql.ResultSet; //guarda meus resultados do SELECT
import java.sql.SQLException; //serve para tratar meus erros caso venha ter do meu banco
import java.util.ArrayList; //lista dinâmica para retornar meus fornecedores
import javax.swing.JOptionPane; //serve para mostrar minhas mensagens na tela
import model.bean.Fornecedor; //importa minha classe fornecedor para que eu possa trabalhar ela

/*
FornecedorDAO.java ele faz o CRUD dos meus fornecedores
*/
public class FornecedorDAO {
    
    public void create(Fornecedor f) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try {
            String query = "INSERT INTO fornecedores(nome_empresa, cnpj, telefone, email, endereco, contato) VALUES (?,?,?,?,?,?)";
            stmt = con.prepareStatement(query);
            stmt.setString(1, f.getNomeEmpresa());
            stmt.setString(2, f.getCnpj());
            stmt.setString(3, f.getTelefone());
            stmt.setString(4, f.getEmail());
            stmt.setString(5, f.getEndereco());
            stmt.setString(6, f.getContato());
            
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Fornecedor cadastrado com sucesso!");            
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao cadastrar Fornecedor. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
    
    public ArrayList<Fornecedor> read() {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        ArrayList<Fornecedor> listaFornecedores = new ArrayList();
        
        try {
            String query = "SELECT * FROM fornecedores ORDER BY id_fornecedor ASC";
            stmt = con.prepareStatement(query);
            
            rs = stmt.executeQuery();
            
            while(rs.next()) {                
                Fornecedor f = new Fornecedor();
                f.setIdFornecedor(rs.getInt("id_fornecedor"));
                f.setNomeEmpresa(rs.getString("nome_empresa"));
                f.setCnpj(rs.getString("cnpj"));
                f.setTelefone(rs.getString("telefone"));
                f.setEmail(rs.getString("email"));
                f.setEndereco(rs.getString("endereco"));
                f.setContato(rs.getString("contato"));
                
                listaFornecedores.add(f);
            }
            
            return listaFornecedores;
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao consultar Fornecedores. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt, rs);
        }
        
        return null;
    }
    
    public Fornecedor read(int id) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        try {
            String query = "SELECT * FROM fornecedores WHERE id_fornecedor = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, id);
            
            rs = stmt.executeQuery();
            
            if(rs.next()) {
                Fornecedor f = new Fornecedor();
                f.setIdFornecedor(rs.getInt("id_fornecedor"));
                f.setNomeEmpresa(rs.getString("nome_empresa"));
                f.setCnpj(rs.getString("cnpj"));
                f.setTelefone(rs.getString("telefone"));
                f.setEmail(rs.getString("email"));
                f.setEndereco(rs.getString("endereco"));
                f.setContato(rs.getString("contato"));
                
                return f;
            }
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao buscar Fornecedor. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt, rs);
        }
        
        return null;
    }
    
    public void update(Fornecedor f) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try {
            String query = "UPDATE fornecedores SET nome_empresa = ?, cnpj = ?, telefone = ?, email = ?, endereco = ?, contato = ? WHERE id_fornecedor = ?";
            stmt = con.prepareStatement(query);
            stmt.setString(1, f.getNomeEmpresa());
            stmt.setString(2, f.getCnpj());
            stmt.setString(3, f.getTelefone());
            stmt.setString(4, f.getEmail());
            stmt.setString(5, f.getEndereco());
            stmt.setString(6, f.getContato());
            stmt.setInt(7, f.getIdFornecedor());
            
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Fornecedor atualizado com sucesso!");            
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao atualizar Fornecedor. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
    
    public void destroy(Fornecedor f) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try {
            String query = "DELETE FROM fornecedores WHERE id_fornecedor = ?";
            stmt = con.prepareStatement(query);            
            stmt.setInt(1, f.getIdFornecedor());
            
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Fornecedor excluído com sucesso!");            
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao excluir Fornecedor. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
}