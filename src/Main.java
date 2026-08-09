import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {

    private static final Scanner sc = new Scanner(System.in);
    private static final SistemaRH sistema = new SistemaRH();

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println(" Bem-vindo(a) ao Sistema de Controle de Ponto");
        System.out.println("========================================");

        int opcao;
        do {
            exibirMenu();
            opcao = lerInteiro("Escolha uma opção: ");

            switch (opcao) {
                case 1 -> cadastrarFuncionario();
                case 2 -> registrarPonto();
                case 3 -> buscarFuncionario();
                case 4 -> removerFuncionario();
                case 5 -> listarRegistros();
                case 6 -> System.out.println("Encerrando o sistema. Até logo!");
                default -> System.out.println("Opção inválida. Tente novamente.");
            }

        } while (opcao != 6);

        sc.close();
    }

    private static void exibirMenu() {
        System.out.println();
        System.out.println("----- MENU -----");
        System.out.println("1 - Cadastrar funcionário");
        System.out.println("2 - Registrar horário (entrada/saída)");
        System.out.println("3 - Buscar funcionário por ID");
        System.out.println("4 - Remover funcionário por ID");
        System.out.println("5 - Listar registros de horas de um funcionário");
        System.out.println("6 - Sair");
    }

    private static void cadastrarFuncionario() {
        System.out.print("Nome do funcionário: ");
        String nome = sc.nextLine();

        int id = lerInteiro("ID do funcionário: ");

        TipoFuncionario tipo = lerTipoFuncionario();
        if (tipo == null) {
            return; // usuário digitou uma opção inválida, a mensagem já foi exibida
        }

        boolean sucesso = sistema.cadastrarFuncionario(nome, id, tipo);
        if (sucesso) {
            System.out.println("Funcionário cadastrado com sucesso.");
        } else {
            System.out.println("Já existe um funcionário com esse ID.");
        }
    }

    private static TipoFuncionario lerTipoFuncionario() {
        System.out.println("Tipos disponíveis:");
        TipoFuncionario[] tipos = TipoFuncionario.values();
        for (int i = 0; i < tipos.length; i++) {
            System.out.println((i + 1) + " - " + tipos[i]);
        }

        int escolha = lerInteiro("Escolha o tipo: ");
        if (escolha < 1 || escolha > tipos.length) {
            System.out.println("Tipo inválido.");
            return null;
        }
        return tipos[escolha - 1];
    }

    private static void registrarPonto() {
        int id = lerInteiro("ID do funcionário: ");

        LocalDate data = lerData("Data (formato AAAA-MM-DD): ");
        if (data == null) return;

        LocalTime entrada = lerHora("Horário de entrada (formato HH:MM): ");
        if (entrada == null) return;

        LocalTime saida = lerHora("Horário de saída (formato HH:MM): ");
        if (saida == null) return;

        SistemaRH.ResultadoRegistro resultado = sistema.registrarPonto(id, data, entrada, saida);
        System.out.println(resultado.mensagem);
    }

    private static void buscarFuncionario() {
        int id = lerInteiro("ID do funcionário: ");
        Funcionario funcionario = sistema.buscarPorId(id);

        if (funcionario == null) {
            System.out.println("Funcionário não encontrado.");
        } else {
            System.out.println(funcionario);
        }
    }

    private static void removerFuncionario() {
        int id = lerInteiro("ID do funcionário: ");
        boolean removido = sistema.removerPorId(id);

        if (removido) {
            System.out.println("Funcionário removido com sucesso.");
        } else {
            System.out.println("Funcionário não encontrado.");
        }
    }

    private static void listarRegistros() {
        int id = lerInteiro("ID do funcionário: ");
        Funcionario funcionario = sistema.buscarPorId(id);

        if (funcionario == null) {
            System.out.println("Funcionário não encontrado.");
            return;
        }

        if (funcionario.getRegistros().isEmpty()) {
            System.out.println("Esse funcionário ainda não possui registros de ponto.");
            return;
        }

        System.out.println("Registros de " + funcionario.getNome() + ":");
        for (RegistroPonto registro : funcionario.getRegistros()) {
            System.out.println("  " + registro);
        }
    }

    // ----- Utilitários de leitura, com validação de formato -----

    private static int lerInteiro(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String texto = sc.nextLine();
            try {
                return Integer.parseInt(texto.trim());
            } catch (NumberFormatException e) {
                System.out.println("Por favor, digite um número válido.");
            }
        }
    }

    private static LocalDate lerData(String mensagem) {
        System.out.print(mensagem);
        String texto = sc.nextLine();
        try {
            return LocalDate.parse(texto.trim());
        } catch (DateTimeParseException e) {
            System.out.println("Data inválida. Use o formato AAAA-MM-DD (ex: 2025-05-20).");
            return null;
        }
    }

    private static LocalTime lerHora(String mensagem) {
        System.out.print(mensagem);
        String texto = sc.nextLine();
        try {
            return LocalTime.parse(texto.trim());
        } catch (DateTimeParseException e) {
            System.out.println("Horário inválido. Use o formato HH:MM (ex: 08:00).");
            return null;
        }
    }
}