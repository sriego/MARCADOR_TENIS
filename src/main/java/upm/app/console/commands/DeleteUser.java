package upm.app.console.commands;

import upm.app.console.Commands;
import upm.app.console.View;
import upm.app.data.models.Rol;
import upm.app.services.UserService;

import java.util.List;

public class DeleteUser implements Commands {
    private final UserService servicio;
    private final View vista;

    public DeleteUser(UserService servicio, View vista) {
        this.servicio = servicio;
        this.vista = vista;
    }

    @Override
    public String valor() {
        return "delete-user";
    }

    @Override
    public String mensajeAyuda() {
        return "Elimina usuario.";
    }

    @Override
    public List<Rol> rolesValidos() {
        return List.of(Rol.ADMIN);
    }

    @Override
    public List<String> params() {
        return List.of("dni");
    }

    @Override
    public void execute(String[] atributos) {
        this.servicio.delete(atributos[0]);
        this.vista.showWhite("Borrado con exito");
    }
}
