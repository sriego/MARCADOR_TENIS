package upm.app.console.commands;

import upm.app.console.Commands;
import upm.app.console.View;
import upm.app.data.models.Rol;
import upm.app.services.MatchService;

import java.util.List;

public class ScoreMatch implements Commands {
    private final MatchService servicio;
    private final View vista;

    public ScoreMatch(MatchService servicio, View vista) {
        this.servicio = servicio;
        this.vista = vista;
    }

    @Override
    public String valor() {
        return "score-match";
    }

    @Override
    public String mensajeAyuda() {
        return "Puntua el partido.";
    }

    @Override
    public List<Rol> rolesValidos() {
        return List.of(Rol.REFEREE);
    }

    @Override
    public List<String> params() {
        return List.of("matchId", "ganadorPunto");
    }

    @Override
    public void execute(String[] atributos) {
        this.servicio.score(Integer.valueOf(atributos[0]), atributos[1]);
        this.vista.showBlue(servicio.read(Integer.valueOf(atributos[0])).getMarcador());
    }
}
