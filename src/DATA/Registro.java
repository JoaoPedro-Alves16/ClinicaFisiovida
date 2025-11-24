
package DATA;

import java.util.Date;


public class Registro {
    
    private int idRegistro;
    private int idPaciente;

    private String nomePaciente;
    private String documento;
    private Date dataNascimento;

    private String sintoma;
    private String doutorResponsavel;
    private Date ultimoAtendimento;
    private String observacoes;
    
    public Registro() {}

    public int getIdRegistro() {
        return idRegistro;
    }

    public void setIdRegistro(int idRegistro) {
        this.idRegistro = idRegistro;
    }

    public int getIdPaciente() {
        return idPaciente;
    }

    public void setIdPaciente(int idPaciente) {
        this.idPaciente = idPaciente;
    }

    public String getNomePaciente() {
        return nomePaciente;
    }

    public void setNomePaciente(String nomePaciente) {
        this.nomePaciente = nomePaciente;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public Date getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(Date dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public String getSintoma() {
        return sintoma;
    }

    public void setSintoma(String sintoma) {
        this.sintoma = sintoma;
    }

    public String getDoutorResponsavel() {
        return doutorResponsavel;
    }

    public void setDoutorResponsavel(String doutorResponsavel) {
        this.doutorResponsavel = doutorResponsavel;
    }

    public Date getUltimoAtendimento() {
        return ultimoAtendimento;
    }

    public void setUltimoAtendimento(Date ultimoAtendimento) {
        this.ultimoAtendimento = ultimoAtendimento;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }
    
    
}
