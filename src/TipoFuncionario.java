/**
 * Representa os tipos de funcionário existentes no sistema.
 * Cada tipo já carrega consigo as regras de negócio que variam
 * conforme o tipo: se pode bater ponto e qual o limite de horas extras.
 */
public enum TipoFuncionario {

    GERENTE(false, 0),
    COORDENADOR(true, 5),
    ANALISTA(true, 3),
    ASSISTENTE(true, 3),
    ESTAGIARIO(false, 0);

    private final boolean podeRegistrarPonto;
    private final int limiteHorasExtras;

    TipoFuncionario(boolean podeRegistrarPonto, int limiteHorasExtras) {
        this.podeRegistrarPonto = podeRegistrarPonto;
        this.limiteHorasExtras = limiteHorasExtras;
    }

    public boolean isPodeRegistrarPonto() {
        return podeRegistrarPonto;
    }

    public int getLimiteHorasExtras() {
        return limiteHorasExtras;
    }
}