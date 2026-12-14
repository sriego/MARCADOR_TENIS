package upm.app.data.models;

import upm.app.data.models.exceptions.InvalidAttributeException;

public class Set extends Entity {
    public final static int TOTAL_JUEGOS = 6;
    public final static int DIFERENCIA = 2;
    public final static int TIE_BREAK_WIN = 7;
    public final static char TENISTA_A = 'A';
    public final static char TENISTA_B = 'B';

    private int juegosA;
    private int juegosB;
    private Service servicio;
    private Game juego;

    public Set() {
        this.juegosA = 0;
        this.juegosB = 0;
        this.servicio = new Service();
        this.juego = new Juego();
    }

    public void start() {
        this.juegosA = 0;
        this.juegosB = 0;
        this.servicio.start();
        this.juego.start();
    }
    public void start(char servicio) {
        this.juegosA = 0;
        this.juegosB = 0;
        this.servicio.start(servicio);
        this.juego.start();
    }

    public boolean score(String ganadorPunto) {
        if (isGanado()) {
            throw new InvalidAttributeException("Este set ya esta ganado");
        }
        if (servicio.getServicioActual() == ' '){
            throw new InvalidAttributeException("No se ha empezado el partido.");
        }
        char jugador = this.servicio.getJugador(ganadorPunto);
        boolean ganaJuego = juego.score(jugador);

        if (ganaJuego){
            sumaPuntos(jugador);
            if (isTieBreak()) {
                this.juego = new TieBreak();
            }else if (!isGanado()){
                this.servicio.nextService();
                this.juego.start();
            }
        }

        return isGanado();
    }

    private void sumaPuntos(char jugador) {
        if (jugador == TENISTA_A) {
            this.juegosA++;
        } else {
            this.juegosB++;
        }
    }

    public int getJuegosA() {
        return juegosA;
    }

    public int getJuegosB() {
        return juegosB;
    }

    public Game getJuego() {
        return juego;
    }

    public Service getServicio() {
        return servicio;
    }

    public void setServicio(Service servicio) {
        this.servicio = servicio;
    }

    public boolean isTieBreak(){
        return juegosA >= TOTAL_JUEGOS && juegosB >= TOTAL_JUEGOS;
    }

    public boolean isGanado() {
        return ((juegosA >= TOTAL_JUEGOS && juegosB <= juegosA - DIFERENCIA)
                || (juegosB >= TOTAL_JUEGOS && juegosA <= juegosB - DIFERENCIA))
                || (isTieBreak() && ((juegosA == TIE_BREAK_WIN && juegosB == TOTAL_JUEGOS)
                                    ||(juegosA == TOTAL_JUEGOS && juegosB == TIE_BREAK_WIN)));
    }

    @Override
    public String toString() {
        return "Set{" +
                "juegosA=" + juegosA +
                ", juegosB=" + juegosB +
                '}';
    }

    public char winner(){
        char ganador = ' ';
        if (isGanado()){
            if ((!isTieBreak() && juegosA>= TOTAL_JUEGOS) || (isTieBreak() && juegosA==TIE_BREAK_WIN)){
                ganador = TENISTA_A;
            } else {
                ganador = TENISTA_B;
            }
        }
        return ganador;
    }
}
