package upm.app.console.commands;

import upm.app.console.Commands;
import upm.app.console.View;
import upm.app.data.models.Rol;
import upm.app.services.CourtService;
import upm.app.data.models.Court;

import java.util.List;

public class CreateCourt implements Commands {
    private final CourtService servicio;
    private final View vista;

    public CreateCourt(CourtService servicio, View vista) {
        this.servicio = servicio;
        this.vista = vista;
    }

    @Override
    public String valor() {
        return "create-court";
    }

    @Override
    public String mensajeAyuda() {
        return "Se crea una pista.";
    }

    @Override
    public List<Rol> rolesValidos() {
        return Rol.authenticated();
    }

    @Override
    public List<String> params() {
        return List.of("nombre", "direccion", "cubierto");
    }

    @Override
    public void execute(String[] atributos) {
        Court creado = this.servicio.create(new Court(atributos[0], atributos[1], Boolean.parseBoolean(atributos[2])));
        this.vista.showBlue(creado.toString() + View.SALTO_LINEA);
    }
}
