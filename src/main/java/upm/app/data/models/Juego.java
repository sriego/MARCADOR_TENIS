package upm.app.data.models;


public class Juego extends Game {
    public final static String[] PUNTOS = {"0", "15", "30", "40", "AD"};
    public final static int DEUCE = 3;
    public final static int WIN = 4;
    public final static int ADVANCE = 4;
    public final static int WIN_AD = 5;


    public Juego() {
        super();
    }

    public boolean score(char jugador) {
        super.score(jugador);
        if (isDeuce() && (puntoA() == ADVANCE && puntoB() == ADVANCE)) {
            setPuntosA(DEUCE);
            setPuntosB(DEUCE);
        }
        return isGanado();
    }

    public boolean isDeuce() {
        return (puntoA() >= DEUCE && puntoB() >= DEUCE);
    }

    @Override
    public boolean isGanado() {
        return (!isDeuce() && (puntoA() == WIN || puntoB() == WIN))
                || (isDeuce() && (puntoA() == WIN_AD || puntoB() == WIN_AD));
    }

    @Override
    public String getPuntosA() {
        return PUNTOS[puntoA()];
    }

    @Override
    public String getPuntosB() {
        return PUNTOS[puntoB()];
    }
}
