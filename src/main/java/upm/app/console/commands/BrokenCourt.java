package upm.app.console.commands;

import upm.app.console.Commands;
import upm.app.console.View;
import upm.app.data.models.Rol;
import upm.app.services.MatchService;

import java.util.List;

public class BrokenCourt implements Commands{
    private final MatchService servicio;
    private final View vista;

    public BrokenCourt(MatchService servicio, View vista) {
        this.servicio = servicio;
        this.vista = vista;
    }

    @Override
    public String valor(){
        return "broken-court";
    }

    @Override
    public String mensajeAyuda(){
        return "Dada una pista rota, se reasignan sus partidos.";
    }

    @Override
    public List<Rol> rolesValidos(){
        return List.of(Rol.REFEREE);
    }

    @Override
    public List<String> params(){
        return List.of("nombrePistaRota");
    }

    @Override
    public void execute(String[]atributos){
        this.servicio.brokenCourt(atributos[0]);
        this.vista.showWhite("Partidos recolocados.");
    }
}
