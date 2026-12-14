package upm.app.console.commands;

import upm.app.console.Commands;
import upm.app.console.View;
import upm.app.data.models.Match;
import upm.app.data.models.Rol;
import upm.app.services.MatchService;

import java.util.List;

public class ReadMatch implements Commands {
    private final MatchService servicio;
    private final View vista;

    public ReadMatch(MatchService servicio, View vista) {
        this.servicio = servicio;
        this.vista = vista;
    }

    @Override
    public String valor() {
        return "read-match";
    }

    @Override
    public String mensajeAyuda() {
        return "Lectura de un partido";
    }

    @Override
    public List<Rol> rolesValidos() {
        return List.of(Rol.REFEREE);
    }

    @Override
    public List<String> params() {
        return List.of("matchId");
    }

    @Override
    public void execute(String[] atributos) {
        Match partido = this.servicio.read(Integer.valueOf(atributos[0]));
        this.vista.showPurple(partido.getMarcador());
    }
}
