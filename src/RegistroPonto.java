import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Representa o registro de ponto de um funcionário em um dia específico:
 * data, horário de entrada, horário de saída, e as horas já calculadas
 * (trabalhadas e extras) a partir desses horários.
 */
public class RegistroPonto {

    private final LocalDate data;
    private final LocalTime horaEntrada;
    private final LocalTime horaSaida;
    private final double horasTrabalhadas;
    private final double horasExtras;

    public RegistroPonto(LocalDate data, LocalTime horaEntrada, LocalTime horaSaida,
                         double horasTrabalhadas, double horasExtras) {
        this.data = data;
        this.horaEntrada = horaEntrada;
        this.horaSaida = horaSaida;
        this.horasTrabalhadas = horasTrabalhadas;
        this.horasExtras = horasExtras;
    }

    public LocalDate getData() {
        return data;
    }

    public LocalTime getHoraEntrada() {
        return horaEntrada;
    }

    public LocalTime getHoraSaida() {
        return horaSaida;
    }

    public double getHorasTrabalhadas() {
        return horasTrabalhadas;
    }

    public double getHorasExtras() {
        return horasExtras;
    }

    /**
     * Calcula quantas horas se passaram entre entrada e saída,
     * já descontando 1 hora de almoço (padrão do sistema).
     */

    public static double calcularHorasTrabalhadas(LocalTime entrada, LocalTime saida) {
        Duration duracao = Duration.between(entrada, saida);
        double horasBrutas = duracao.toMinutes() / 60.0;
        double horasComAlmoco = horasBrutas - 1.0; // 1h de almoço descontada por padrão
        return Math.max(0, horasComAlmoco);
    }

    @Override
    public String toString() {
        return String.format(
                "Data: %s | Entrada: %s | Saída: %s | Horas trabalhadas: %.2f | Horas extras: %.2f",
                data, horaEntrada, horaSaida, horasTrabalhadas, horasExtras
        );
    }
}