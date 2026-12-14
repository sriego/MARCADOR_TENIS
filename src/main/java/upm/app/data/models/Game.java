package upm.app.data.models;

import upm.app.data.models.exceptions.InvalidAttributeException;

public class Game {
    private int puntosA;
    private int puntosB;

    public Game() {
        this.puntosA = 0;
        this.puntosB = 0;
    }

    public boolean score(char jugador){
        if (isGanado()) {
            throw new InvalidAttributeException("Este juego ya esta ganado.");
        }
        sumaPuntos(jugador);

        return this.isGanado();
    }

    private void sumaPuntos(char jugador) {
        if (jugador == Set.TENISTA_A) {
            this.puntosA++;
        } else {
            this.puntosB++;
        }
    }

    public void start() {
        this.puntosA = 0;
        this.puntosB = 0;
    }

    public boolean isGanado() {
        return true;
    }

    public void setPuntosA(int puntosA) {
        this.puntosA = puntosA;
    }

    public void setPuntosB(int puntosB) {
        this.puntosB = puntosB;
    }

    public String getPuntosA() {
        return String.valueOf(puntosA);
    }

    public String getPuntosB() {
        return String.valueOf(puntosB);
    }

    protected int puntoA(){
        return puntosA;
    }
    protected int puntoB(){
        return puntosB;
    }
}
