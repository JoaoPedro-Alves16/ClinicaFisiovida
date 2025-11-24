package DATA;

import java.sql.PreparedStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PacienteDAO {

    Connection conn;
    PreparedStatement st; //execução dos comandos SQL
    ResultSet rs; //recebe dados do banco para manipulação

    public String url = "jdbc:mysql://localhost:3306/fisiovida";//nome do banco de dados na máquina do usuário
    public String user = "root"; // login
    public String password = "root"; //senha

    public boolean conectar() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // Carrega o driver JDBC
            conn = DriverManager.getConnection(url, user, password);
            System.out.println("Conexão estabelecida com sucesso");
            return true;
        } catch (ClassNotFoundException | SQLException ex) {
            System.out.println("Erro ao conectar: " + ex.getMessage());
            return false;
        }
    }

    public void desconectar() {
        try {
            if (conn != null && !conn.isClosed()) {
                conn.close();
            }
        } catch (SQLException ex) {
            System.err.println("Erro ao fechar conexão: " + ex.getMessage());
        }
    }

    public Paciente consultarPorDocumento(String documento) throws SQLException {
        Paciente p = null;
        String sql = "SELECT * FROM paciente WHERE documento = ?";

        if (!conectar()) {
            return null;
        }
        try (PreparedStatement st = conn.prepareStatement(sql)) {
            st.setString(1, documento);

            try (ResultSet rs = st.executeQuery()) {
                if (rs.next()) {
                    p = new Paciente();
                    p.setIdPaciente(rs.getInt("idPaciente"));
                    p.setNome(rs.getString("nome"));
                    p.setDocumento(rs.getString("documento"));
                    p.setConvenio(rs.getString("convenio"));
                }
            }
            return p;
        } catch (SQLException ex) {
            System.err.println("Erro ao consultar paciente por documento: " + ex.getMessage());
            return null;
        } finally {
            desconectar();
        }
    }

    public int cadastrar(Paciente p) {
        int status;
        try {
            st = conn.prepareStatement("INSERT INTO paciente (nome, datanascimento, email, documento, telefone, logradouro, bairro, numero, cidade, cep, uf, convenio, numerocarteirinha) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)");
            st.setString(1, p.getNome());
            java.sql.Date dataSQL = new java.sql.Date(p.getDataNascimento().getTime());
            st.setDate(2, dataSQL);
            st.setString(3, p.getEmail());
            st.setString(4, p.getDocumento());
            st.setString(5, p.getTelefone());
            st.setString(6, p.getLogradouro());
            st.setString(7, p.getBairro());
            st.setInt(8, p.getNumero());
            st.setString(9, p.getCidade());
            st.setString(10, p.getCEP());
            st.setString(11, p.getUF());
            st.setString(12, p.getConvenio());
            st.setString(13, p.getNumeroCarteirinha());
            status = st.executeUpdate();
            return status;
        } catch (SQLException ex) {
            System.out.println("Erro ao conectar: " + ex.getMessage());
            return ex.getErrorCode();
        }
    }

    public boolean excluir(String nome) {
        try {
            st = conn.prepareStatement("DELETE FROM paciente WHERE nome =?");
            st.setString(1, nome);
            int linhaExcluida = st.executeUpdate();
            return linhaExcluida > 0;
        } catch (SQLException ex) {
            System.out.println("Erro ao conectar" + ex.getMessage());
            return false;
        }
    }

    public Paciente consultar(String nome) {
        try {
            Paciente p = new Paciente();
            st = conn.prepareStatement("SELECT * FROM paciente WHERE nome =?");
            st.setString(1, nome);
            rs = st.executeQuery();

            if (rs.next()) {

                p.setIdPaciente(rs.getInt("idPaciente"));
                p.setNome(rs.getString("nome"));
                p.setDataNascimento(rs.getDate("datanascimento"));
                p.setEmail(rs.getString("email"));
                p.setDocumento(rs.getString("documento"));
                p.setTelefone(rs.getString("telefone"));
                p.setLogradouro(rs.getString("logradouro"));
                p.setBairro(rs.getString("bairro"));
                p.setNumero(rs.getInt("numero"));
                p.setCidade(rs.getString("cidade"));
                p.setCEP(rs.getString("cep"));
                p.setUF(rs.getString("uf"));
                p.setConvenio(rs.getString("convenio"));
                p.setNumeroCarteirinha(rs.getString("numerocarteirinha"));
                return p;
            } else {
                return null;
            }
        } catch (SQLException ex) {
            System.out.println("Erro ao conectar" + ex.getMessage());
            return null;
        }
    }

    public int atualizar(Paciente p) {
        int status;
        try {
            st = conn.prepareStatement("UPDATE paciente SET nome = ?, datanascimento = ?, email = ?, documento = ?, telefone = ?, logradouro = ?, bairro = ?, numero = ?, cidade = ?, cep = ?, uf = ?, convenio = ?, numerocarteirinha = ? WHERE idpaciente = ?");
            st.setString(1, p.getNome());
            java.sql.Date dataSQL = new java.sql.Date(p.getDataNascimento().getTime());
            st.setDate(2, dataSQL);
            st.setString(3, p.getEmail());
            st.setString(4, p.getDocumento());
            st.setString(5, p.getTelefone());
            st.setString(6, p.getLogradouro());
            st.setString(7, p.getBairro());
            st.setInt(8, p.getNumero());
            st.setString(9, p.getCidade());
            st.setString(10, p.getCEP());
            st.setString(11, p.getUF());
            st.setString(12, p.getConvenio());
            st.setString(13, p.getNumeroCarteirinha());

            st.setInt(14, p.getIdPaciente());
            status = st.executeUpdate();
            return status;
        } catch (SQLException ex) {
            System.out.println("Erro ao conectar" + ex.getMessage());
            return ex.getErrorCode();
        }
    }

    public List<Paciente> getPaciente(String nome) {
        String sql = "SELECT * FROM paciente WHERE nome LIKE ?";
        List<Paciente> lista = new ArrayList<>();

        if (conn == null) {
            System.out.println("getPaciente: conexão é nula. Verifique dao.conectar().");
            return lista;
        }
        if (nome == null) {
            nome = "";
        }
        nome = nome.trim();

        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, "%" + nome + "%");
            try (ResultSet rs = pst.executeQuery()) {
                while (rs.next()) {
                    Paciente p = new Paciente();
                    p.setNome(rs.getString("nome"));
                    p.setDataNascimento(rs.getDate("datanascimento"));
                    p.setEmail(rs.getString("email"));
                    p.setDocumento(rs.getString("documento"));
                    p.setTelefone(rs.getString("telefone"));
                    p.setLogradouro(rs.getString("logradouro"));
                    p.setBairro(rs.getString("bairro"));
                    p.setNumero(rs.getInt("numero"));
                    p.setCidade(rs.getString("cidade"));
                    p.setCEP(rs.getString("cep"));
                    p.setUF(rs.getString("uf"));
                    p.setConvenio(rs.getString("convenio"));
                    p.setNumeroCarteirinha(rs.getString("numerocarteirinha"));
                    lista.add(p);
                }
            }
        } catch (SQLException ex) {
            System.err.println("Erro em getPaciente: " + ex.getMessage());
            ex.printStackTrace();
        }
        System.out.println("getPaciente: encontrados " + lista.size() + " resultados para '" + nome + "'");
        return lista;
    }
}
