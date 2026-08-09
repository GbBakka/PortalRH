import java.util.ArrayList;
import java.util.List;

public class Funcionario {

    private String nome;
    private final int id;
    private TipoFuncionario tipoFuncionario;
    private final List<RegistroPonto> registros;

    public Funcionario(String nome, int id, TipoFuncionario tipoFuncionario) {
        this.nome = nome;
        this.id = id;
        this.tipoFuncionario = tipoFuncionario;
        this.registros = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getId() {
        return id;
    }

    public TipoFuncionario getTipoFuncionario() {
        return tipoFuncionario;
    }

    public void setTipoFuncionario(TipoFuncionario tipoFuncionario) {
        this.tipoFuncionario = tipoFuncionario;
    }

    public List<RegistroPonto> getRegistros() {
        return registros;
    }

    public void adicionarRegistro(RegistroPonto registro) {
        registros.add(registro);
    }

    @Override
    public String toString() {
        return String.format("ID: %d | Nome: %s | Tipo: %s", id, nome, tipoFuncionario);
    }
}