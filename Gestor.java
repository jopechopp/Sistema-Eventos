import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

public class Gestor {
    private ArrayList<Evento> eventos = new ArrayList<>();
    private ArrayList<Usuario> usuarios = new ArrayList<>();
    private Usuario usuarioLogado;
    private Scanner scanner;

    public Gestor(Scanner scanner) {
        this.scanner = scanner;
    }

    public void cadastrarUsuario() {
        System.out.println("---CADASTRAR USUARIO---\nDigite o login:");
        String login = scanner.nextLine();
        System.out.println("Digite a senha:");
        String senha = scanner.nextLine();
        System.out.println("Digite o CPF:");
        String cpf = scanner.nextLine();
        System.out.println("Digite a cidade:");
        String cidade = scanner.nextLine();

        Usuario novoUsuario = new Usuario(login, senha, cpf, cidade);
        usuarios.add(novoUsuario);
        System.out.println("Usuario cadastrado com sucesso!");
    }

    public void cadastrarEvento() {
        System.out.println("---CADASTRAR EVENTO---\nDigite o nome do evento:");
        String nome = scanner.nextLine();
        System.out.println("Digite o endereco do evento:");
        String endereco = scanner.nextLine();
        System.out.println("Digite o horario do evento (dd/MM/yyyy HH:mm):");
        String horarioTexto = scanner.nextLine();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        LocalDateTime horario = LocalDateTime.parse(horarioTexto, formatter);

        System.out.println("Descricao do evento:");
        String descricao = scanner.nextLine();

        System.out.println("Categoria do evento:");
        System.out.println("1-FESTA 2-SHOW 3-ESPORTIVO 4-TEATRO 5-CINEMA 6-ANIVERSARIO 7-CHURRASCO 8-PAGODE 9-BALADA");
        int opcao = scanner.nextInt();
        scanner.nextLine();

        Categoria categoria;
        switch (opcao) {
            case 1: categoria = Categoria.FESTA; break;
            case 2: categoria = Categoria.SHOW; break;
            case 3: categoria = Categoria.ESPORTIVO; break;
            case 4: categoria = Categoria.TEATRO; break;
            case 5: categoria = Categoria.CINEMA; break;
            case 6: categoria = Categoria.ANIVERSARIO; break;
            case 7: categoria = Categoria.CHURRASCO; break;
            case 8: categoria = Categoria.PAGODE; break;
            case 9: categoria = Categoria.BALADA; break;
            default: categoria = Categoria.FESTA; break;
        }

        Evento novoEvento = new Evento(nome, endereco, horario, descricao, categoria, usuarioLogado);
        eventos.add(novoEvento);
        System.out.println("Evento cadastrado com sucesso!");
    }

    public void confirmarPresenca() {
        System.out.println("---CONFIRMAR PRESENCA---");

        if (eventos.isEmpty()) {
            System.out.println("Nenhum evento disponivel.");
            return;
        }

        for (int i = 0; i < eventos.size(); i++) {
            System.out.println(i + " - " + eventos.get(i).getNome());
        }

        System.out.println("Digite o numero do evento:");
        int opcao = scanner.nextInt();
        scanner.nextLine();

        Evento eventoEscolhido = eventos.get(opcao);

        if (eventoEscolhido.getUsuariosConfirmados().contains(usuarioLogado)) {
            System.out.println("Voce ja confirmou presenca neste evento.");
            return;
        }

        eventoEscolhido.getUsuariosConfirmados().add(usuarioLogado);
        usuarioLogado.getEventosConfirmados().add(eventoEscolhido);

        System.out.println("Presenca confirmada!");
    }

    public void cancelarPresenca() {
        System.out.println("---CANCELAR PRESENCA---");
        ArrayList<Evento> meusEventos = usuarioLogado.getEventosConfirmados();

        if (meusEventos.isEmpty()) {
            System.out.println("Voce nao tem presenca confirmada em nenhum evento.");
            return;
        }

        for (int i = 0; i < meusEventos.size(); i++) {
            System.out.println(i + " - " + meusEventos.get(i).getNome());
        }

        System.out.println("Digite o numero do evento para cancelar:");
        int opcao = scanner.nextInt();
        scanner.nextLine();

        Evento eventoEscolhido = meusEventos.get(opcao);

        eventoEscolhido.getUsuariosConfirmados().remove(usuarioLogado);
        usuarioLogado.getEventosConfirmados().remove(eventoEscolhido);

        System.out.println("Presenca cancelada!");
    }

    public void excluirEvento() {
        System.out.println("---EXCLUIR EVENTO---");

        if (eventos.isEmpty()) {
            System.out.println("Nenhum evento disponivel.");
            return;
        }

        for (int i = 0; i < eventos.size(); i++) {
            System.out.println(i + " - " + eventos.get(i).getNome());
        }

        System.out.println("Digite o numero do evento para excluir:");
        int opcao = scanner.nextInt();
        scanner.nextLine();

        Evento eventoEscolhido = eventos.get(opcao);

        if (eventoEscolhido.getCriador() == usuarioLogado) {
            eventos.remove(eventoEscolhido);
            System.out.println("Evento excluido!");
        } else {
            System.out.println("Apenas o criador pode excluir este evento.");
        }
    }

    public void consultarEventos() {
        System.out.println("---CONSULTAR EVENTOS---");

        if (eventos.isEmpty()) {
            System.out.println("Nenhum evento cadastrado.");
            return;
        }

        eventos.sort((e1, e2) -> e1.getHorario().compareTo(e2.getHorario()));

        LocalDateTime agora = LocalDateTime.now();

        for (int i = 0; i < eventos.size(); i++) {
            Evento e = eventos.get(i);
            String status = "";

            if (e.getHorario().isBefore(agora)) {
                status = "[ENCERRADO]";
            } else {
                status = "[PROXIMO]";
            }

            if (e.getUsuariosConfirmados().contains(usuarioLogado)) {
                status += " CONFIRMADO";
            }

            System.out.println(i + " - " + e.getNome() + " | " + e.getHorario() + " " + status);
        }
    }

    public boolean login() {
        System.out.println("---LOGIN---\nDigite o login:");
        String login = scanner.nextLine();
        System.out.println("Digite a senha:");
        String senha = scanner.nextLine();

        for (Usuario u : usuarios) {
            if (u.getLogin().equals(login) && u.getSenha().equals(senha)) {
                usuarioLogado = u;
                System.out.println("Bem-vindo, " + login + "!");
                return true;
            }
        }

        System.out.println("Login ou senha incorretos.");
        return false;
    }

    public void salvarUsuarios() {
        try {
            PrintWriter writer = new PrintWriter(new FileWriter("users.data"));

            for (Usuario u : usuarios) {
                writer.println(u.getLogin() + ";" + u.getSenha() + ";" + u.getCpf() + ";" + u.getCidade());
            }

            writer.close();
        } catch (Exception ex) {
            System.out.println("Erro ao salvar usuarios.");
        }
    }

    public void carregarUsuarios() {
        try {
            BufferedReader reader = new BufferedReader(new FileReader("users.data"));
            String linha;

            while ((linha = reader.readLine()) != null) {
                String[] dados = linha.split(";");
                String login = dados[0];
                String senha = dados[1];
                String cpf = dados[2];
                String cidade = dados[3];

                Usuario usuario = new Usuario(login, senha, cpf, cidade);
                usuarios.add(usuario);
            }

            reader.close();
        } catch (Exception ex) {
            System.out.println("Nenhum arquivo de usuarios encontrado. Iniciando vazio.");
        }
    }

    public void salvarEventos() {
        try {
            PrintWriter writer = new PrintWriter(new FileWriter("events.data"));

            for (Evento e : eventos) {
                String confirmados = "";
                for (Usuario u : e.getUsuariosConfirmados()) {
                    confirmados += u.getLogin() + ",";
                }

                writer.println(e.getNome() + ";" + e.getEndereco() + ";" + e.getHorario() + ";" + e.getDescricao() + ";" + e.getCategoria() + ";" + e.getCriador().getLogin() + ";" + confirmados);
            }

            writer.close();
        } catch (Exception ex) {
            System.out.println("Erro ao salvar eventos.");
        }
    }

    public void carregarEventos() {
        try {
            BufferedReader reader = new BufferedReader(new FileReader("events.data"));
            String linha;

            while ((linha = reader.readLine()) != null) {
                String[] dados = linha.split(";");
                String nome = dados[0];
                String endereco = dados[1];
                LocalDateTime horario = LocalDateTime.parse(dados[2]);
                String descricao = dados[3];
                Categoria categoria = Categoria.valueOf(dados[4]);
                Usuario criador = buscarUsuarioPorLogin(dados[5]);

                Evento evento = new Evento(nome, endereco, horario, descricao, categoria, criador);

                if (dados.length > 6 && !dados[6].isEmpty()) {
                    String[] logins = dados[6].split(",");
                    for (String login : logins) {
                        Usuario u = buscarUsuarioPorLogin(login);
                        if (u != null) {
                            evento.getUsuariosConfirmados().add(u);
                            u.getEventosConfirmados().add(evento);
                        }
                    }
                }

                eventos.add(evento);
            }

            reader.close();
        } catch (Exception ex) {
            System.out.println("Nenhum arquivo de eventos encontrado. Iniciando vazio.");
        }
    }

    private Usuario buscarUsuarioPorLogin(String login) {
        for (Usuario u : usuarios) {
            if (u.getLogin().equals(login)) {
                return u;
            }
        }
        return null;
    }
}
