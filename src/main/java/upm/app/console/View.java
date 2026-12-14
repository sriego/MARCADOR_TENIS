package upm.app.console;

import upm.app.data.models.Court;
import upm.app.data.models.Match;
import upm.app.data.models.Referee;
import upm.app.data.models.User;

import java.util.List;

public class View {
    public static final String COMMAND = "app>";
    public static final String RESET = "\u001B[0m";

    public static final String PURPLE = "\u001B[35m";
    public static final String WHITE = "\u001B[37m";
    public static final String BLUE = "\u001B[34m";
    public static final String YELLOW = "\u001B[33m";
    public static final String RED = "\u001B[31m";

    public static final String ESPACIO = " ";
    public static final String TABULADOR = "    ";
    public static final String SALTO_LINEA = "\n";

    public void showPurple(String mensaje) {
        System.out.print(PURPLE + mensaje + ESPACIO + RESET);
    }

    public void showWhite(String mensaje) {
        System.out.print(WHITE + mensaje + ESPACIO + RESET);
    }

    public void showBlue(String mensaje) {
        System.out.print(BLUE + mensaje + ESPACIO + RESET);
    }

    public void showYellow(String mensaje) {
        System.out.print(YELLOW + mensaje + ESPACIO + RESET);
    }

    public void showComando(String nombre) {
        System.out.print(SALTO_LINEA + WHITE + nombre + YELLOW + COMMAND + ESPACIO + RESET);
    }

    public void showUsers(List<User> users) {
        showPurple("LISTA:" + View.SALTO_LINEA);
        showPurple("[");

        users.forEach(u -> {
            showPurple(" " + u.toString());
            showYellow(View.SALTO_LINEA + "____________" + View.SALTO_LINEA);
        });
        showPurple("]");
    }

    public void showCourts(List<Court> courts) {
        showPurple("LISTA:" + View.SALTO_LINEA);
        showPurple("[");
        courts.forEach(c -> {
            showPurple(" " + c.toString());
            showYellow(View.SALTO_LINEA + "____________" + View.SALTO_LINEA);
        });
        showPurple("]");
    }

    public void showMatches(List<Match> matches) {
        showPurple("LISTA:" + View.SALTO_LINEA);
        showPurple("[");
        matches.forEach(m -> {
            showPurple(" " + m.toString());
            showYellow(View.SALTO_LINEA + "____________" + View.SALTO_LINEA);
        });
        showPurple("]");
    }

    public void showReferees(List<Referee> referees) {
        showPurple("LISTA:" + View.SALTO_LINEA);
        showPurple("[");
        referees.forEach(r -> {
            showPurple(" " + r.toString());
            showYellow(View.SALTO_LINEA + "____________" + View.SALTO_LINEA);
        });
        showPurple("]");
    }

    public void showError(String mensaje) {
        System.out.print(RED + mensaje + ESPACIO + RESET);
    }
}
