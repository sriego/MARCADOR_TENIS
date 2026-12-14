package upm.app.console.commands;

import upm.app.console.Commands;
import upm.app.console.View;
import upm.app.data.models.Rol;
import upm.app.data.models.Match;
import upm.app.services.MatchService;

import java.time.LocalDateTime;
import java.util.List;

public class CreateMatch implements Commands {
    private final MatchService servicio;
    private final View vista;

    public CreateMatch(MatchService servicio, View vista) {
        this.servicio = servicio;
        this.vista = vista;
    }

    @Override
    public String valor() {
        return "create-match";
    }

    @Override
    public String mensajeAyuda() {
        return "Se crea un partido.";
    }

    @Override
    public List<Rol> rolesValidos() {
        return Rol.authenticated();
    }

    @Override
    public List<String> params() {
        return List.of("nombre", "dniTenistaA", "dniTenistaB", "nombrePista", "dia", "mes", "año", "hora", "min");
    }

    @Override
    public void execute(String[] atributos) {
        Match creado = this.servicio.create(atributos[0], atributos[1], atributos[2], atributos[3], LocalDateTime.of(Integer.parseInt(atributos[6]), Integer.parseInt(atributos[5]), Integer.parseInt(atributos[4]), Integer.parseInt(atributos[7]), Integer.parseInt(atributos[8])));
        this.vista.showBlue(creado.toString() + View.SALTO_LINEA);
    }
}
