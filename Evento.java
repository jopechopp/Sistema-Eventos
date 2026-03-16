import java.time.LocalDateTime;
import java.util.ArrayList;

public class Evento {
    private String nome;
    private String endereco;
    private LocalDateTime horario;
    private String descricao;
    private Categoria categoria;
    private Usuario criador;
    private ArrayList<Usuario> usuariosConfirmados = new ArrayList<>();

    public Evento(String nome, String endereco, LocalDateTime horario, String descricao, Categoria categoria, Usuario criador) {
        this.nome = nome;
        this.endereco = endereco;
        this.horario = horario;
        this.descricao = descricao;
        this.categoria = categoria;
        this.criador = criador;
    }

    public String getNome() {
        return nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public LocalDateTime getHorario() {
        return horario;
    }

    public String getDescricao() {
        return descricao;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public Usuario getCriador() {
        return criador;
    }

    public ArrayList<Usuario> getUsuariosConfirmados() {
        return usuariosConfirmados;
    }
}
