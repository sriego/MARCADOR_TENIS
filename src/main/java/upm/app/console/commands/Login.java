package upm.app.console.commands;

import upm.app.console.CommandLineInterface;
import upm.app.console.Commands;
import upm.app.data.models.Rol;
import upm.app.data.models.User;
import upm.app.services.UserService;

import java.util.List;

public class Login implements Commands {
    private final CommandLineInterface cli;
    private final UserService servicio;

    public Login(CommandLineInterface cli, UserService servicio) {
        this.cli = cli;
        this.servicio = servicio;
    }

    @Override
    public String valor() {
        return "login";
    }

    @Override
    public String mensajeAyuda() {
        return "Inicia Sesion a un usuario.";
    }

    @Override
    public List<Rol> rolesValidos() {
        return Rol.all();
    }

    @Override
    public List<String> params() {
        return List.of("dni", "password");
    }

    @Override
    public void execute(String[] atributos) {
        User usuario = this.servicio.login(atributos[0], atributos[1]);
        this.cli.setUser(usuario);
    }
}
