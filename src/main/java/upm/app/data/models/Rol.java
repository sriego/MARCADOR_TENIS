package upm.app.data.models;

import java.util.List;

public enum Rol {
    ADMIN, NONE, JUGADOR, MANAGENT, REFEREE;

    public static List<Rol> all() {
        return List.of(Rol.values());
    }

    public static List<Rol> authenticated() {
        return List.of(Rol.JUGADOR, Rol.ADMIN, Rol.MANAGENT, Rol.REFEREE);
    }
}
