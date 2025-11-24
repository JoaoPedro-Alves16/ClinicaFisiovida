package DATA;

import java.sql.PreparedStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Date;
import java.sql.Time;

public class AgendamentoDAO {

    Connection conn;
    PreparedStatement st; //execução dos comandos SQL
    ResultSet rs; //recebe dados do banco para manipulação

    // Dados de acesso ao banco
    public String url = "jdbc:mysql://localhost:3306/fisiovida";//nome do banco de dados na máquina do usuário
    public String user = "root"; // login
    public String password = "root"; //senha

    // Conecta ao banco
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
    // Fecha a conexão

    public void desconectar() {
        try {
            if (conn != null && !conn.isClosed()) {
                conn.close();
            }
        } catch (SQLException ex) {
            // Adicione um log ou mensagem de erro se a conexão não fechar
            System.err.println("Erro ao fechar conexão: " + ex.getMessage());
        }
    }

    private int buscarIdPaciente(String documento) throws SQLException {
        String sql = "SELECT idPaciente FROM paciente WHERE documento = ?";
        try (PreparedStatement st = conn.prepareStatement(sql)) {
            st.setString(1, documento);
            try (ResultSet rs = st.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("idPaciente");
                }
            }
        }
        return -1;
    }

    // 1. CADASTRAR (Inserir)
    public int inserir(Agendamento agendamento) throws SQLException {
        int idPaciente = agendamento.getIdPaciente(); // Prioriza o ID se já estiver na VIEW

        // Se o ID não foi setado (igual a zero), busca pelo Nome e Documento (lógica original)
        if (idPaciente == 0) {
            idPaciente = buscarIdPaciente(agendamento.getNomePaciente());
        }

        if (idPaciente == -1 || idPaciente == 0) {
            // Agora, se o PacienteDAO não encontrou ou a VIEW não carregou, lança exceção.
            throw new SQLException("Paciente não encontrado para agendar. Use a função PESQUISAR Paciente.");
        }

        // ... (restante da inserção - OK) ...
        String sql = "INSERT INTO agendamento (idPaciente, dataConsulta, horaConsulta) VALUES (?, ?, ?)";

        try (PreparedStatement st = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            st.setInt(1, idPaciente); // Usa o ID garantido
            st.setDate(2, agendamento.getDataConsulta());
            st.setTime(3, agendamento.getHoraConsulta());

            int affectedRows = st.executeUpdate();
            // ... (resto do método - OK) ...
            if (affectedRows > 0) {
                // ... (obter generated keys) ...
                return 1;
            }
            return 0;
        }
    }

    // 2. PESQUISAR (Read)
    public Agendamento pesquisar(String nome, String documento, java.sql.Date dataSql, Time horaSql) throws SQLException {
        Agendamento agendamento = null;
        String sql = "SELECT a.idAgendamento, a.idPaciente, p.nome, p.documento, a.dataConsulta, a.horaConsulta "
                + "FROM agendamento a JOIN paciente p ON a.idPaciente = p.idPaciente "
                + "WHERE p.nome = ? AND p.documento = ? AND a.dataConsulta = ? AND a.horaConsulta = ?";

        try (PreparedStatement st = conn.prepareStatement(sql)) {
            st.setString(1, nome);
            st.setString(2, documento);
            st.setDate(3, dataSql);
            st.setTime(4, horaSql);

            try (ResultSet rs = st.executeQuery()) {
                if (rs.next()) {
                    agendamento = new Agendamento();
                    agendamento.setIdAgendamento(rs.getInt("idAgendamento"));
                    agendamento.setIdPaciente(rs.getInt("idPaciente"));
                    agendamento.setNomePaciente(rs.getString("nome"));
                    agendamento.setDocumentoPaciente(rs.getString("documento"));
                    agendamento.setDataConsulta(rs.getDate("dataConsulta"));
                    agendamento.setHoraConsulta(rs.getTime("horaConsulta"));
                }
            }
        }
        return agendamento;
    }

    public boolean atualizar(Agendamento agendamento) throws SQLException {
        String sql = "UPDATE agendamento SET dataConsulta = ?, horaConsulta = ? WHERE idAgendamento = ?";

        try (PreparedStatement st = conn.prepareStatement(sql)) {
            st.setDate(1, agendamento.getDataConsulta());
            st.setTime(2, agendamento.getHoraConsulta());
            st.setInt(3, agendamento.getIdAgendamento());

            return st.executeUpdate() > 0;
        }
    }

    public boolean excluir(int idAgendamento) throws SQLException {
        String sql = "DELETE FROM agendamento WHERE idAgendamento = ?";

        try (PreparedStatement st = conn.prepareStatement(sql)) {
            st.setInt(1, idAgendamento);
            return st.executeUpdate() > 0;
        }
    }
    
    public Agendamento buscarUltimoAgendamentoPorPaciente(String documento) throws SQLException {
    int idPaciente = buscarIdPaciente(documento);
    if (idPaciente == -1) {
        return null; 
    }

    String sql = "SELECT a.idAgendamento, a.dataConsulta, a.horaConsulta "
               + "FROM agendamento a "
               + "WHERE a.idPaciente = ? "
               + "ORDER BY a.dataConsulta DESC, a.horaConsulta DESC LIMIT 1";

    try (PreparedStatement st = conn.prepareStatement(sql)) {
        st.setInt(1, idPaciente);
        try (ResultSet rs = st.executeQuery()) {
            if (rs.next()) {
                Agendamento a = new Agendamento();
                
                a.setIdAgendamento(rs.getInt("idAgendamento"));
                a.setDataConsulta(rs.getDate("dataConsulta"));
                a.setHoraConsulta(rs.getTime("horaConsulta"));
                return a;
            }
        }
    }
    return null; 
}
}
