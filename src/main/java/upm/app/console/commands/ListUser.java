package upm.app.console.commands;

import upm.app.console.Commands;
import upm.app.console.View;
import upm.app.data.models.Rol;
import upm.app.data.models.User;
import upm.app.services.UserService;

import java.util.List;

public class ListUser implements Commands {
    private final UserService servicio;
    private final View vista;

    public ListUser(UserService servicio, View vista) {
        this.servicio = servicio;
        this.vista = vista;
    }

    @Override
    public String valor() {
        return "list-user";
    }

    @Override
    public String mensajeAyuda() {
        return "Lista de usuarios.";
    }

    @Override
    public List<Rol> rolesValidos() {
        return Rol.authenticated();
    }

    @Override
    public List<String> params() {
        return List.of();
    }

    @Override
    public void execute(String[] atributos) {
        List<User> lista = servicio.findAll();
        this.vista.showUsers(lista);
    }
}
