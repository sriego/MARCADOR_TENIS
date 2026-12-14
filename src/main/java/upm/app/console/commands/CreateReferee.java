package upm.app.console.commands;

import upm.app.console.Commands;
import upm.app.console.View;
import upm.app.data.models.Referee;
import upm.app.data.models.Rol;
import upm.app.services.RefereeService;

import java.util.List;

public class CreateReferee implements Commands {
    private final RefereeService servicio;
    private final View vista;

    public CreateReferee(RefereeService servicio, View vista) {
        this.servicio = servicio;
        this.vista = vista;
    }

    @Override
    public String valor() {
        return "create-referee";
    }

    @Override
    public String mensajeAyuda() {
        return "Se crea un arbitro.";
    }

    @Override
    public List<Rol> rolesValidos() {
        return List.of(Rol.REFEREE);
    }

    @Override
    public List<String> params() {
        return List.of("dni", "nombreCompleto", "telefono", "edad", "sexo", "password", "codigo", "categoria");
    }

    @Override
    public void execute(String[] atributos) {
        Referee creado = this.servicio.create(new Referee(atributos[0], atributos[1], Integer.valueOf(atributos[2]), Integer.valueOf(atributos[3]), atributos[4], atributos[5], Integer.valueOf(atributos[6]), atributos[7]));
        this.vista.showBlue(creado.toString() + View.SALTO_LINEA);
    }
}
