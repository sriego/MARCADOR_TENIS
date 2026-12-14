package upm.app.console.commands;

import upm.app.console.Commands;
import upm.app.console.View;
import upm.app.data.models.Referee;
import upm.app.data.models.Rol;
import upm.app.services.RefereeService;

import java.util.List;

public class ListReferee implements Commands {
    private final RefereeService servicio;
    private final View vista;

    public ListReferee(RefereeService servicio, View vista) {
        this.servicio = servicio;
        this.vista = vista;
    }

    @Override
    public String valor() {
        return "list-referee";
    }

    @Override
    public String mensajeAyuda() {
        return "Lista de usuarios.";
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
        List<Referee> lista = servicio.findAll();
        this.vista.showReferees(lista);
    }
}
