package DATA;

import java.sql.PreparedStatement;
import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;

public class RegistroDAO {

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

    // INSERIR
    public boolean inserir(Registro r) throws SQLException {

        String sql = "INSERT INTO registro "
                + "(idPaciente, nomePaciente, documento, dataNascimento, sintoma, "
                + "doutorResponsavel, ultimoAtendimento, observacoes) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        st = conn.prepareStatement(sql);

        st.setInt(1, r.getIdPaciente());
        st.setString(2, r.getNomePaciente());
        st.setString(3, r.getDocumento());

        // conversão correta
        st.setDate(4, new java.sql.Date(r.getDataNascimento().getTime()));

        st.setString(5, r.getSintoma());
        st.setString(6, r.getDoutorResponsavel());

        // conversão correta
        st.setDate(7, new java.sql.Date(r.getUltimoAtendimento().getTime()));

        st.setString(8, r.getObservacoes());

        return st.executeUpdate() > 0;
    }

    public Registro pesquisar(String documento) throws SQLException {
        String sql = "SELECT * FROM registro WHERE documento = ?";

        st = conn.prepareStatement(sql);
        st.setString(1, documento);

        rs = st.executeQuery();

        if (rs.next()) {
            Registro r = new Registro();

            r.setIdRegistro(rs.getInt("idRegistro"));
            r.setIdPaciente(rs.getInt("idPaciente"));
            r.setNomePaciente(rs.getString("nomePaciente"));
            r.setDocumento(rs.getString("documento"));
            r.setDataNascimento(rs.getDate("dataNascimento"));
            r.setSintoma(rs.getString("sintoma"));
            r.setDoutorResponsavel(rs.getString("doutorResponsavel"));
            r.setUltimoAtendimento(rs.getDate("ultimoAtendimento"));
            r.setObservacoes(rs.getString("observacoes"));
            return r;
        }
        return null;
    }

    public boolean atualizar(Registro r) throws SQLException {

        String sql = "UPDATE registro SET "
                + "sintoma = ?, doutorResponsavel = ?, ultimoAtendimento = ?, observacoes = ? "
                + "WHERE idregistro = ?";

        st = conn.prepareStatement(sql);

        st.setString(1, r.getSintoma());
        st.setString(2, r.getDoutorResponsavel());

        // conversão correta
        st.setDate(3, new java.sql.Date(r.getUltimoAtendimento().getTime()));

        st.setString(4, r.getObservacoes());
        st.setInt(5, r.getIdRegistro());

        return st.executeUpdate() > 0;
    }

    public boolean excluir(int idRegistro) throws SQLException {
        String sql = "DELETE FROM registro WHERE idregistro = ?";

        st = conn.prepareStatement(sql);
        st.setInt(1, idRegistro);

        return st.executeUpdate() > 0;
    }
}
