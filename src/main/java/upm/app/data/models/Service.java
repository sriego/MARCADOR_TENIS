package upm.app.data.models;

import upm.app.data.models.exceptions.InvalidAttributeException;

public class Service extends Entity {
    private final static double CARA = 0.5;

    private char servicioActual;
    private char restoActual;

    public Service() {
        this.servicioActual = ' ';
        this.restoActual = ' ';
    }

    public void start() {
        if (Math.random() > CARA) {
            this.servicioActual = Set.TENISTA_A;
            this.restoActual = Set.TENISTA_B;
        } else {
            this.servicioActual = Set.TENISTA_B;
            this.restoActual = Set.TENISTA_A;
        }
    }

    public void start(char servicio) {
        if (servicio == Set.TENISTA_A) {
            this.servicioActual = Set.TENISTA_A;
            this.restoActual = Set.TENISTA_B;
        } else {
            this.servicioActual = Set.TENISTA_B;
            this.restoActual = Set.TENISTA_A;
        }
    }

    public char getJugador(String jugador) {
        if (servicioActual == ' ') {
            throw new InvalidAttributeException("No se ha establecido el servicio.");
        }
        if (Servicio.fromString(jugador).esService()) {
            return servicioActual;
        } else {
            return restoActual;
        }
    }

    public void nextService() {
        char aux = restoActual;
        restoActual = servicioActual;
        servicioActual = aux;
    }

    public char getServicioActual() {
        return servicioActual;
    }

    public char getRestoActual() {
        return restoActual;
    }

}
