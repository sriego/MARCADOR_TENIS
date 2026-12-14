package upm.app.console.commands;

import upm.app.console.Commands;
import upm.app.console.View;
import upm.app.data.models.Rol;
import upm.app.data.models.Match;
import upm.app.services.MatchService;

import java.util.List;

public class ListMatch implements Commands {
    private final MatchService servicio;
    private final View vista;

    public ListMatch(MatchService servicio, View vista) {
        this.servicio = servicio;
        this.vista = vista;
    }

    @Override
    public String valor() {
        return "list-match";
    }

    @Override
    public String mensajeAyuda() {
        return "Lista de partidos.";
    }

    @Override
    public List<Rol> rolesValidos() {
        return List.of(Rol.REFEREE);
    }

    @Override
    public List<String> params() {
        return List.of();
    }

    @Override
    public void execute(String[] atributos) {
        List<Match> lista = servicio.findAll();
        this.vista.showMatches(lista);
    }
}
