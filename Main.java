import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Gestor gestor = new Gestor(scanner);
        gestor.carregarUsuarios();
        gestor.carregarEventos();

        // Tela inicial: cadastro ou login
        boolean logado = false;
        while (!logado) {
            System.out.println("\n---SISTEMA DE EVENTOS---");
            System.out.println("1 - Cadastrar usuario");
            System.out.println("2 - Login");
            int opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1: gestor.cadastrarUsuario(); break;
                case 2: logado = gestor.login(); break;
            }
        }

        // Menu principal
        int opcao = 0;
        while (opcao != 6) {
            System.out.println("\n---MENU---");
            System.out.println("1 - Cadastrar evento");
            System.out.println("2 - Consultar eventos");
            System.out.println("3 - Confirmar presenca");
            System.out.println("4 - Cancelar presenca");
            System.out.println("5 - Excluir evento");
            System.out.println("6 - Sair");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1: gestor.cadastrarEvento(); break;
                case 2: gestor.consultarEventos(); break;
                case 3: gestor.confirmarPresenca(); break;
                case 4: gestor.cancelarPresenca(); break;
                case 5: gestor.excluirEvento(); break;
                case 6:
                    gestor.salvarUsuarios();
                    gestor.salvarEventos();
                    System.out.println("Ate logo!");
                    break;
            }
        }
    }
}
