package upm.app.console.commands;

import upm.app.console.CommandLineInterface;
import upm.app.console.Commands;
import upm.app.data.models.Referee;
import upm.app.data.models.Rol;
import upm.app.services.RefereeService;

import java.util.List;

public class LoginReferee implements Commands {
    private final RefereeService servicio;
    private final CommandLineInterface cli;

    public LoginReferee(RefereeService servicio, CommandLineInterface cli) {
        this.servicio = servicio;
        this.cli = cli;
    }

    @Override
    public String valor() {
        return "login-referee";
    }

    @Override
    public String mensajeAyuda() {
        return "Inicia Sesion a un arbitro.";
    }

    @Override
    public List<Rol> rolesValidos() {
        return Rol.all();
    }

    @Override
    public List<String> params() {
        return List.of("codigo", "password");
    }

    @Override
    public void execute(String[] atributos) {
        Referee arbitro = this.servicio.login(Integer.parseInt(atributos[0]), atributos[1]);
        this.cli.setUser(arbitro);
    }
}
