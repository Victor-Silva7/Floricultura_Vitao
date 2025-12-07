package conexao;

import java.sql.Connection; //serve para mostrar que minha conexão está ativa com meu banco
import java.sql.DriverManager; //serve para estabelecer minha conexão com o banco usando url, user e senha
import java.sql.PreparedStatement; //serve para executar meus comenados do sql
import java.sql.ResultSet; //guarda quando eu realizo uma consulta SELECT 
import java.sql.SQLException; //serve para tratar meus erros que possa vir a acontecer com meu banco
import java.util.logging.Level; //serve para definir o nível de severidade do log (info = informação, warning = estranheza e severe = erro grave)
import java.util.logging.Logger; //serve para registrar minhas mensagens de erro

/*
Conexao.java é responsável por gerir a conexão com meu banco de dados
*/
public class Conexao {
    // Configurações de conexão com o banco de dados
    private static final String URL = "jdbc:mysql://localhost:3306/bd_floricultura_vitao";
    private static final String USUARIO = "root";
    private static final String SENHA = "root";
    
    
    public static Connection getConexao() {
        try {
            return DriverManager.getConnection(URL, USUARIO, SENHA);
        } catch (SQLException ex) {
            Logger.getLogger(Conexao.class.getName()).log(Level.SEVERE, null, ex);
            throw new RuntimeException("Erro na conexão com o Banco de Dados: " + ex.getMessage());
        } 
    }
    
    /**
     * Fecha a conexão com o banco de dados
     * @param con Conexão a ser fechada
     */
    public static void fecharConexao(Connection con) {
        try {
            if (con != null) {
                con.close();
            }
        } catch (SQLException ex) {
            Logger.getLogger(Conexao.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    /**
     * Fecha a conexão e o PreparedStatement
     * @param con Conexão a ser fechada
     * @param stmt PreparedStatement a ser fechado
     */
    public static void fecharConexao(Connection con, PreparedStatement stmt) {
        fecharConexao(con);
        
        try {
            if (stmt != null) {
                stmt.close();
            }
        } catch (SQLException ex) {
            Logger.getLogger(Conexao.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    /**
     * Fecha a conexão, PreparedStatement e ResultSet
     * @param con Conexão a ser fechada
     * @param stmt PreparedStatement a ser fechado
     * @param rs ResultSet a ser fechado
     */
    public static void fecharConexao(Connection con, PreparedStatement stmt, ResultSet rs) {
        fecharConexao(con, stmt);
        
        try {
            if (rs != null) {
                rs.close();
            }
        } catch (SQLException ex) {
            Logger.getLogger(Conexao.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}