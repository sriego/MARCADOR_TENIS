package upm.app.console.commands;

import upm.app.console.Commands;
import upm.app.console.View;
import upm.app.data.models.Rol;
import upm.app.data.models.User;
import upm.app.services.UserService;

import java.util.List;

public class CreateUser implements Commands {
    private final UserService servicio;
    private final View vista;

    public CreateUser(UserService servicio, View vista) {
        this.servicio = servicio;
        this.vista = vista;
    }

    @Override
    public String valor() {
        return "create-user";
    }

    @Override
    public String mensajeAyuda() {
        return "Se crea un usuario.";
    }

    @Override
    public List<Rol> rolesValidos() {
        return Rol.authenticated();
    }

    @Override
    public List<String> params() {
        return List.of("dni", "nombreCompleto", "telefono", "edad", "sexo", "password");
    }

    @Override
    public void execute(String[] atributos) {
        User creado = this.servicio.create(new User(atributos[0], atributos[1], Integer.valueOf(atributos[2]), Integer.valueOf(atributos[3]), atributos[4], atributos[5]));
        this.vista.showBlue(creado.toString() + View.SALTO_LINEA);
    }
}
