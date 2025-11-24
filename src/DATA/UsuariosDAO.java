
package DATA;
import java.sql.PreparedStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.DriverManager;

public class UsuariosDAO {
    Connection conn;
    PreparedStatement st;
    ResultSet rs;

    public String url = "jdbc:mysql://localhost:3306/fisiovida";
    public String user = "root";
    public String password = "root";

    public boolean conectar() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(url, user, password);
            return true;
        } catch (Exception e) {
            System.out.println("Erro ao conectar: " + e.getMessage());
            return false;
        }
    }

    public void desconectar() {
        try {
            if (conn != null && !conn.isClosed()) {
                conn.close();
            }
        } catch (SQLException e) {
            System.out.println("Erro ao desconectar: " + e.getMessage());
        }
    }
    public Usuarios autenticarUsuario(String login, String senha) {
        // SQL busca um usuário que corresponda a AMBOS login E senha
        String sql = "SELECT id, nome, login, senha, tipo FROM usuarios WHERE login = ? AND senha = ?";
        Usuarios usuario = null;

        if (conectar()) {
            try {
                // 1. Prepara o Statement (evita SQL Injection)
                st = conn.prepareStatement(sql);
                
                // 2. Define os parâmetros
                st.setString(1, login);
                st.setString(2, senha);
                
                // 3. Executa a consulta
                rs = st.executeQuery(); 

                if (rs.next()) {
                    // Se encontrou (rs.next() retorna true), mapeia os dados para o objeto Usuarios
                    usuario = new Usuarios();
                    usuario.setId(rs.getInt("id"));
                    usuario.setNome(rs.getString("nome"));
                    usuario.setLogin(rs.getString("login"));
                    usuario.setSenha(rs.getString("senha")); 
                    usuario.setTipo(rs.getString("tipo"));
                }
                
            } catch (SQLException erro) {
                System.err.println("Erro na autenticação (SQL): " + erro.getMessage());
            } finally {
                // Garante que a desconexão ocorra
                desconectar(); 
            }
        }
        return usuario;
    }
}

