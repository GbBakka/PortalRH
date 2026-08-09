import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.Map;

/**
 * Concentra toda a lógica de negócio: cadastro, busca, remoção e
 * registro de ponto. O Main não sabe COMO nada é validado — só chama
 * os métodos daqui.
 */
public class SistemaRH {

    private static final LocalTime LIMITE_ENTRADA_MINIMO = LocalTime.of(6, 0);
    private static final LocalTime LIMITE_SAIDA_MAXIMO = LocalTime.of(22, 0);
    private static final double JORNADA_PADRAO_HORAS = 8.0;

    private final Map<Integer, Funcionario> funcionarios = new HashMap<>();

    /**
     * Cadastra um novo funcionário. Retorna false se já existir um
     * funcionário com esse id.
     */
    public boolean cadastrarFuncionario(String nome, int id, TipoFuncionario tipo) {
        if (funcionarios.containsKey(id)) {
            return false;
        }
        funcionarios.put(id, new Funcionario(nome, id, tipo));
        return true;
    }

    public Funcionario buscarPorId(int id) {
        return funcionarios.get(id);
    }

    public boolean removerPorId(int id) {
        return funcionarios.remove(id) != null;
    }

    /**
     * Resultado de uma tentativa de registro de ponto: ou deu certo,
     * ou veio com uma mensagem explicando por que foi recusado.
     */
    public static class ResultadoRegistro {
        public final boolean sucesso;
        public final String mensagem;

        private ResultadoRegistro(boolean sucesso, String mensagem) {
            this.sucesso = sucesso;
            this.mensagem = mensagem;
        }

        static ResultadoRegistro erro(String mensagem) {
            return new ResultadoRegistro(false, mensagem);
        }

        static ResultadoRegistro ok() {
            return new ResultadoRegistro(true, "Registro realizado com sucesso.");
        }
    }

    public ResultadoRegistro registrarPonto(int id, LocalDate data, LocalTime entrada, LocalTime saida) {
        Funcionario funcionario = funcionarios.get(id);

        // 1. O funcionário existe?
        if (funcionario == null) {
            return ResultadoRegistro.erro("Funcionário não encontrado.");
        }

        // 2. Esse tipo bate ponto?
        TipoFuncionario tipo = funcionario.getTipoFuncionario();
        if (!tipo.isPodeRegistrarPonto()) {
            return ResultadoRegistro.erro(
                    "Funcionários do tipo " + tipo + " não batem ponto."
            );
        }

        // 3. Os horários fazem sentido?
        if (!saida.isAfter(entrada)) {
            return ResultadoRegistro.erro("O horário de saída deve ser posterior ao de entrada.");
        }
        if (entrada.isBefore(LIMITE_ENTRADA_MINIMO)) {
            return ResultadoRegistro.erro("O horário de entrada não pode ser antes das 06:00.");
        }
        if (saida.isAfter(LIMITE_SAIDA_MAXIMO)) {
            return ResultadoRegistro.erro("O horário de saída não pode ser após as 22:00.");
        }

        // 4. Calcula horas trabalhadas (já descontando 1h de almoço)
        double horasTrabalhadas = RegistroPonto.calcularHorasTrabalhadas(entrada, saida);

        // 5. Calcula horas extras
        double horasExtras = Math.max(0, horasTrabalhadas - JORNADA_PADRAO_HORAS);

        // 6. Respeita o limite de horas extras do tipo?
        if (horasExtras > tipo.getLimiteHorasExtras()) {
            return ResultadoRegistro.erro(String.format(
                    "Limite de horas extras excedido. %s pode fazer no máximo %d hora(s) extra(s) por dia (calculado: %.2f).",
                    tipo, tipo.getLimiteHorasExtras(), horasExtras
            ));
        }

        // 7. Tudo certo: cria e adiciona o registro
        RegistroPonto registro = new RegistroPonto(data, entrada, saida, horasTrabalhadas, horasExtras);
        funcionario.adicionarRegistro(registro);
        return ResultadoRegistro.ok();
    }
}