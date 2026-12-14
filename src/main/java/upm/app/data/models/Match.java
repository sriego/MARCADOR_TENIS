package upm.app.data.models;

import upm.app.data.models.exceptions.InvalidAttributeException;

import java.time.LocalTime;
import java.time.LocalDateTime;

public class Match extends Entity {
    public final static LocalTime EMPIEZA = LocalTime.of(8, 0);
    public final static LocalTime TERMINA = LocalTime.of(20, 0);

    public final static int TOTAL_SETS = 3;
    public final static int SETS_NECESARIO = TOTAL_SETS / 2 + 1;

    private String nombre;
    private User tenistaA;
    private User tenistaB;
    private Court pista;
    private LocalDateTime fecha;
    private final Set[] sets;


    public Match(String nombre, User tenistaA, User tenistaB, Court pista, LocalDateTime fecha) {
        setNombre(nombre);
        this.tenistaA = tenistaA;
        setTenistaB(tenistaB);
        this.pista = pista;
        this.fecha = fecha;
        this.sets = new Set[TOTAL_SETS];
    }

    public void start() {
        this.sets[0] = new Set();
        this.sets[0].start();
    }

    public void score(String ganadorPunto) {
        if (this.isGanado()) {
            throw new InvalidAttributeException("Partido terminado.");
        }
        if (sets[setActual()] == null){
            throw new InvalidAttributeException("Hay que empezar el partido antes.");
        }
        boolean gana = sets[setActual()].score(ganadorPunto);
        char rest = sets[setActual()].getServicio().getRestoActual();

        if (gana && setActual()+1 <TOTAL_SETS && !isGanado()){
            this.sets[setActual()+1] = new Set();
            this.sets[setActual()].start(rest);
        }
    }
    public boolean isGanado(){
        return totalSets(Set.TENISTA_A) == SETS_NECESARIO || totalSets(Set.TENISTA_B) == SETS_NECESARIO;
    }

    public int totalSets(char jugador){
        int i = 0;
        int puntos = 0;
        while (i < TOTAL_SETS && sets[i] != null){
            if (jugador == sets[i].winner()){
                puntos++;
            }
            i++;
        }
        return puntos;
    }

    public int setActual(){
        int i = sets.length-1;
        while (i > 0 && sets[i] == null){
            i--;
        }
        return i;
    }
    public User getServicioActual(){
        User ganador = null;
        if (sets[setActual()].getServicio().getServicioActual() == Set.TENISTA_A){
            ganador = tenistaA;
        } else if (sets[setActual()].getServicio().getServicioActual() == Set.TENISTA_B) {
            ganador = tenistaB;
        }
        return ganador;
    }
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new InvalidAttributeException("Este campo es obligatorio.");
        }
        this.nombre = nombre;
    }

    public User getTenistaA() {
        return tenistaA;
    }

    public void setTenistaA(User tenistaA) {
        if (this.tenistaB != null && this.tenistaB.getDni().equals(tenistaA.getDni())) {
            throw new InvalidAttributeException("No pueden ser el mismo tenista.");
        }
        this.tenistaA = tenistaA;
    }

    public User getTenistaB() {
        return tenistaB;
    }

    public void setTenistaB(User tenistaB) {
        if (this.tenistaA != null && this.tenistaA.getDni().equals(tenistaB.getDni())) {
            throw new InvalidAttributeException("No pueden ser el mismo tenista.");
        }
        this.tenistaB = tenistaB;
    }

    public Court getPista() {
        return pista;
    }

    public void setPista(Court pista) {
        this.pista = pista;
    }

    public Set[] getSets() {
        return sets;
    }

    public User getGanador() {
        User ganador = null;
        if (totalSets(Set.TENISTA_A) == SETS_NECESARIO){
            ganador = tenistaA;
        } else if (totalSets(Set.TENISTA_B) == SETS_NECESARIO) {
            ganador = tenistaB;
        }
        return ganador;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public boolean dentroHorario(){
        return !(this.fecha.toLocalTime().isBefore(EMPIEZA)
                || this.fecha.toLocalTime().isAfter(TERMINA));
    }

    @Override
    public String toString() {
        if (getGanador() == null) {
            return "MATCH\n" +
                    "--> Nombre: '" + nombre + "' \n" +
                    "--> Tenista A: '" + tenistaA.getNombreCompleto() + "' \n" +
                    "--> Tenista B: '" + tenistaB.getNombreCompleto() + "' \n" +
                    "--> Pista: '" + pista.getNombre() + "' \n" +
                    "--> Fecha: " + fecha + "\n";
        } else {
            return "MATCH\n" +
                    "--> Nombre: '" + nombre + "' \n" +
                    "--> Tenista A: '" + tenistaA.getNombreCompleto() + "' \n" +
                    "--> Tenista B: '" + tenistaB.getNombreCompleto() + "' \n" +
                    "--> Pista: '" + pista.getNombre() + "\n" +
                    "--> Ganador: '" + getGanador().getNombreCompleto() + "' \n" +
                    "--> Fecha: '" + fecha + "\n";
        }

    }

    public String getMarcador() {
        String arriba = tenistaA.getNombreCompleto() + ": |";
        String abajo = tenistaB.getNombreCompleto() + ": |";

        for (int i = 0; i < setActual(); i++) {
            arriba += sets[i].getJuegosA() + "|";
            abajo += sets[i].getJuegosB() + "|";
        }
        for (int i = 0; i < TOTAL_SETS - setActual(); i++) {
            arriba += "0|";
            abajo += "0|";
        }

        arriba += "{" + sets[setActual()].getJuego().getPuntosA() + "}";
        abajo += "{" + sets[setActual()].getJuego().getPuntosB() + "}";

        if (sets[setActual()].getServicio().getServicioActual() == Set.TENISTA_A) {
            return "* " + arriba + "\n  " + abajo;
        } else if (sets[setActual()].getServicio().getServicioActual() == Set.TENISTA_B) {
            return "  " + arriba + "\n* " + abajo;
        } else {
            return "  " + arriba + "\n  " + abajo;
        }
    }
}
