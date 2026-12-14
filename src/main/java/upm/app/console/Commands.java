package upm.app.console;

import upm.app.data.models.Rol;

import java.util.List;

public interface Commands {

    String valor();

    String mensajeAyuda();

    List<Rol> rolesValidos();

    List<String> params();

    void execute(String[] atributos);

    default String help() {
        StringBuilder resultado = new StringBuilder(this.valor());
        this.params().stream()
                .reduce((at1, at2) -> at1 + Delimeters.PARAMETROS.getValor() + at2)
                .ifPresent(atributossConcatenados -> resultado.append(Delimeters.COMANDO.getValor()).append(atributossConcatenados));
        return resultado.append(". ").append(this.mensajeAyuda()).toString();
    }

}
