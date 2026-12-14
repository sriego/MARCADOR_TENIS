package upm.app.console.commands;

import upm.app.console.CommandLineInterface;
import upm.app.console.Commands;
import upm.app.data.models.Rol;

import java.util.List;

public class Help implements Commands {
    private final CommandLineInterface cli;

    public Help(CommandLineInterface cli) {
        this.cli = cli;
    }

    @Override
    public String valor() {
        return "help";
    }

    @Override
    public String mensajeAyuda() {
        return "Muestra la ayuda.";
    }

    @Override
    public List<Rol> rolesValidos() {
        return Rol.all();
    }

    @Override
    public List<String> params() {
        return List.of();
    }

    @Override
    public void execute(String[] atributos) {
        this.cli.help();
    }
}
