package upm.app.data.models;

public class TieBreak extends Game{
    public final static int WIN = 7;
    public final static int DIFF = 2;

    public TieBreak() {
        super();
    }

    @Override
    public boolean isGanado() {
        return ((puntoA() >= WIN && puntoB() <= puntoA() - DIFF) || (puntoB() >= WIN && puntoA() <= puntoB() - DIFF));
    }
}
