package upm.app.console;

public enum Delimeters {
    COMANDO(":"), PARAMETROS(",");

    private final String valor;

    Delimeters(String valor) {
        this.valor = valor;
    }

    public String getValor() {
        return this.valor;
    }
}
