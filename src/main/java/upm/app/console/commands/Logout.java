package upm.app.console.commands;

import upm.app.console.CommandLineInterface;
import upm.app.console.Commands;
import upm.app.data.models.Rol;

import java.util.List;

public class Logout implements Commands {
    private final CommandLineInterface cli;

    public Logout(CommandLineInterface cli) {
        this.cli = cli;
    }

    @Override
    public String valor() {
        return "logout";
    }

    @Override
    public String mensajeAyuda() {
        return "Cierra Sesion del usuario.";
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
        this.cli.setUser(null);
    }
}
