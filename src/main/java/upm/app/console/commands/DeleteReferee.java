package upm.app.console.commands;

import upm.app.console.Commands;
import upm.app.console.View;
import upm.app.data.models.Rol;
import upm.app.services.RefereeService;

import java.util.List;

public class DeleteReferee implements Commands {
    private final RefereeService servicio;
    private final View vista;

    public DeleteReferee(RefereeService servicio, View vista) {
        this.servicio = servicio;
        this.vista = vista;
    }

    @Override
    public String valor() {
        return "delete-referee";
    }

    @Override
    public String mensajeAyuda() {
        return "Elimina Arbitro.";
    }

    @Override
    public List<Rol> rolesValidos() {
        return List.of(Rol.ADMIN);
    }

    @Override
    public List<String> params() {
        return List.of("codigo");
    }

    @Override
    public void execute(String[] atributos) {
        this.servicio.delete(Integer.valueOf(atributos[0]));
        this.vista.showWhite("Borrado con exito");
    }
}
