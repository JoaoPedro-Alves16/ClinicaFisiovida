package DATA;

import java.sql.PreparedStatement;
import java.sql.Connection;
import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.math.BigDecimal;
import java.sql.DriverManager;

public class VendasDAO {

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

    private Vendas extrairVendas(ResultSet rs) throws SQLException {
        Vendas venda = new Vendas();
        venda.setIdVenda(rs.getInt("idVenda"));
        venda.setDocumento(rs.getString("documento"));
        venda.setIdPaciente(rs.getInt("idPaciente"));
        venda.setConvenio(rs.getString("convenio"));
        venda.setValor(rs.getBigDecimal("valor"));
        venda.setFormaPagamento(rs.getString("formapagamento"));
        return venda;
    }

    public boolean cadastrarVendas(Vendas venda) {
        String sql = "INSERT INTO vendas (documento, idPaciente, convenio, valor, formapagamento) VALUES (?, ?, ?, ?, ?)";

        if (!conectar()) {
            return false;
        }
        try {
            st = conn.prepareStatement(sql);

            st.setString(1, venda.getDocumento());
            st.setInt(2, venda.getIdPaciente());
            st.setString(3, venda.getConvenio());
            st.setBigDecimal(4, venda.getValor());
            st.setString(5, venda.getFormaPagamento());

            st.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("Erro ao cadastrar venda: " + e.getMessage());
            return false;
        } finally {
            desconectar();
        }
    }

    public Vendas buscarVendasPorDocumento(String documento) {
        String sql = "SELECT * FROM vendas WHERE documento = ?";
        Vendas venda = null;

        if (!conectar()) {
            return null;
        }
        try {
            st = conn.prepareStatement(sql);
            st.setString(1, documento);

            rs = st.executeQuery();

            if (rs.next()) {
                venda = extrairVendas(rs);
            }
        } catch (SQLException e) {
            System.err.println("Erro ao buscar venda por documento: " + e.getMessage());
        } finally {
            desconectar();
        }
        return venda;
    }

    public boolean editarVendas(Vendas venda) {
        String sql = "UPDATE vendas SET valor = ?, formapagamento = ? WHERE idVenda = ?";

        if (!conectar()) {
            return false;
        }
        try {
            st = conn.prepareStatement(sql);
            st.setBigDecimal(1, venda.getValor());
            st.setString(2, venda.getFormaPagamento());
            st.setInt(3, venda.getIdVenda());

            int linhasAfetadas = st.executeUpdate();
            return linhasAfetadas > 0;
        } catch (SQLException e) {
            System.err.println("Erro ao editar venda: " + e.getMessage());
            return false;
        } finally {
            desconectar();
        }
    }

    public boolean excluirVendas(int idVenda) {
        String sql = "DELETE FROM vendas WHERE idVenda = ?";

        if (!conectar()) {
            return false;
        }
        try {
            st = conn.prepareStatement(sql);
            st.setInt(1, idVenda);

            int linhasAfetadas = st.executeUpdate();
            return linhasAfetadas > 0;
        } catch (SQLException e) {
            System.err.println("Erro ao excluir venda: " + e.getMessage());
            return false;
        } finally {
            desconectar();
        }
    }
}
