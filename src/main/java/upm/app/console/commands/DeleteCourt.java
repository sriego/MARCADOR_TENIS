package upm.app.console.commands;

import upm.app.console.Commands;
import upm.app.console.View;
import upm.app.data.models.Rol;
import upm.app.services.CourtService;

import java.util.List;

public class DeleteCourt implements Commands {
    private final CourtService servicio;
    private final View vista;

    public DeleteCourt(CourtService servicio, View vista) {
        this.servicio = servicio;
        this.vista = vista;
    }

    @Override
    public String valor() {
        return "delete-court";
    }

    @Override
    public String mensajeAyuda() {
        return "Elimina pista.";
    }

    @Override
    public List<Rol> rolesValidos() {
        return Rol.authenticated();
    }

    @Override
    public List<String> params() {
        return List.of("nombre");
    }

    @Override
    public void execute(String[] atributos) {
        this.servicio.delete(atributos[0]);
        this.vista.showWhite("Borrado con exito");
    }
}
