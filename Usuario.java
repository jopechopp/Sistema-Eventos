import java.util.ArrayList;

public class Usuario {
    private String login;
    private String senha;
    private String cpf;
    private String cidade;
    private ArrayList<Evento> eventosConfirmados = new ArrayList<>();

    public Usuario(String login, String senha, String cpf, String cidade) {
        this.login = login;
        this.senha = senha;
        this.cpf = cpf;
        this.cidade = cidade;
    }

    public String getLogin() {
        return login;
    }

    public String getSenha() {
        return senha;
    }

    public String getCpf() {
        return cpf;
    }

    public String getCidade() {
        return cidade;
    }

    public ArrayList<Evento> getEventosConfirmados() {
        return eventosConfirmados;
    }
}
