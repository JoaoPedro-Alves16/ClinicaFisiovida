
package DATA;

public class Usuarios {


    private int id;
    private String nome;
    private String login;
    private String senha;
    private String tipo; // Ex: 'Admin', 'Oper' ou 'User'

    /**
     * Construtor para inicializar todos os atributos.
     */
    public Usuarios(int id, String nome, String login, String senha, String tipo) {
        this.id = id;
        this.nome = nome;
        this.login = login;
        this.senha = senha;
        this.tipo = tipo;
    }

  
    public Usuarios() {

    }

    // Getters e Setters 
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    
    public boolean temPermissaoParaTela(String nomeTela) {
        if (this.tipo == null) {
            return false;
        }

        switch (this.tipo) {
            case "Admin":
                // Admin (adm@adm.com) pode acessar todas as 4 telas
                return nomeTela.equals("AgendamentoConsulta") ||
                       nomeTela.equals("CadastroPaciente") ||
                       nomeTela.equals("RegistroConsulta") ||
                       nomeTela.equals("RegistroVendas");

            case "Atend":
                // Atendente (atend@atend.com) pode acessar 3 telas
                return nomeTela.equals("AgendamentoConsulta") ||
                       nomeTela.equals("CadastroPaciente") ||
                       nomeTela.equals("RegistroVendas");

            case "Fisio":
                // Fisioterapeuta (fisio@fisio.com) pode acessar apenas 1 tela
                return nomeTela.equals("RegistroConsulta");

            default:
                return false;
        }
    }

}

