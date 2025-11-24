package DATA;

import java.math.BigDecimal;
import java.util.Date;

public class Vendas {

    private int idVenda;
    private String documento;
    private int idPaciente;
    private String convenio;
    private BigDecimal valor;
    private String formaPagamento;

    public Vendas() {
    }

    public Vendas(String documento, int idPaciente, String convenio,
            BigDecimal valor, String formaPagamento, Date dataRegistro) {
        this.documento = documento;
        this.idPaciente = idPaciente;
        this.convenio = convenio;
        this.valor = valor;
        this.formaPagamento = formaPagamento;
    }

    public Vendas(int idVenda, String documento, int idPaciente, String convenio,
            BigDecimal valor, String formaPagamento, Date dataRegistro) {
        this(documento, idPaciente, convenio, valor, formaPagamento, dataRegistro);
        this.idVenda = idVenda;
    }

    public int getIdVenda() {
        return idVenda;
    }

    public void setIdVenda(int idVenda) {
        this.idVenda = idVenda;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public int getIdPaciente() {
        return idPaciente;
    }

    public void setIdPaciente(int idPaciente) {
        this.idPaciente = idPaciente;
    }

    public String getConvenio() {
        return convenio;
    }

    public void setConvenio(String convenio) {
        this.convenio = convenio;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public String getFormaPagamento() {
        return formaPagamento;
    }

    public void setFormaPagamento(String formaPagamento) {
        this.formaPagamento = formaPagamento;
    }

}
