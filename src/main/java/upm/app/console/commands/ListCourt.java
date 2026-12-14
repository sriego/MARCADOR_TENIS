package upm.app.console.commands;

import upm.app.console.Commands;
import upm.app.console.View;
import upm.app.data.models.Rol;
import upm.app.data.models.Court;
import upm.app.services.CourtService;

import java.util.List;

public class ListCourt implements Commands {
    private final CourtService servicio;
    private final View vista;

    public ListCourt(CourtService servicio, View vista) {
        this.servicio = servicio;
        this.vista = vista;
    }

    @Override
    public String valor() {
        return "list-court";
    }

    @Override
    public String mensajeAyuda() {
        return "Lista de pistas";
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
        List<Court> lista = servicio.findAll();
        this.vista.showCourts(lista);
    }
}
