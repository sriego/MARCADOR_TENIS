package upm.app.data.models;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import upm.app.data.models.exceptions.InvalidAttributeException;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class SetTest {
    private Set set;

    @BeforeEach
    void before() {
        set = new Set();
    }

    @Test
    void startTest() {
        set.start();
        assertEquals(0, set.getJuegosA());
        assertEquals(0, set.getJuegosB());
        assertFalse(set.isGanado());
    }

    @Test
    void scoreTestExceptionNoInicializado() {
        Exception exception = assertThrows(InvalidAttributeException.class, () -> {
            set.score("service");
        });
        String expected = "No se ha empezado el partido.";
        String actual = exception.getMessage();
        assertTrue(actual.contains(expected));
    }
    @Test
    void scoreTestService() {
        set.start();
        boolean gana = set.score("service");
        assertEquals(set.getJuegosA(), 0);
        assertEquals(set.getJuegosB(), 0);
        assertFalse(gana);
        assertEquals(' ', set.winner());
    }

    @Test
    void scoreTestRest() {
        set.start();
        boolean gana = set.score("rest");
        assertEquals(set.getJuegosA(), 0);
        assertEquals(set.getJuegosB(), 0);
        assertFalse(gana);
        assertEquals(' ', set.winner());
    }

    private boolean ganarJuegoService() {
        boolean retorno = false;
        for (int i = 0; i < Juego.WIN; i++) {
            retorno = set.score("service");
        }
        return retorno;
    }

    private boolean ganarJuegoRest() {
        boolean retorno = false;
        for (int i = 0; i < Juego.WIN; i++) {
            retorno = set.score("rest");
        }
        return retorno;
    }

    @Test
    void scoreTestGanaJuegoService() {
        set.start();
        char serv = set.getServicio().getServicioActual();
        boolean gana = ganarJuegoService();
        int juegos = serv==Set.TENISTA_A ? set.getJuegosA() : set.getJuegosB();

        assertEquals(1, juegos);
        assertEquals(serv, set.getServicio().getRestoActual());
        assertFalse(gana);
        assertEquals(' ', set.winner());
    }

    @Test
    void scoreTestGanaJuegoResto() {
        set.start();
        char rest = set.getServicio().getRestoActual();
        boolean gana = ganarJuegoRest();
        int juegos = rest==Set.TENISTA_A ? set.getJuegosA() : set.getJuegosB();

        assertEquals(1, juegos);
        assertEquals(rest, set.getServicio().getServicioActual());
        assertFalse(gana);
        assertEquals(' ', set.winner());
    }

    @Test
    void scoreTestGanaSetServiceEnRango() {
        set.start();
        char serv = set.getServicio().getServicioActual();
        for (int j = 0; j < Set.TOTAL_JUEGOS; j++) {
            if (j % 2 == 0) {
                ganarJuegoService();
            } else {
                ganarJuegoRest();
            }
        }
        int juegos = serv==Set.TENISTA_A ? set.getJuegosA() : set.getJuegosB();

        assertEquals(Set.TOTAL_JUEGOS, juegos);
        assertTrue(set.isGanado());
        assertEquals(serv, set.winner());
    }

    @Test
    void scoreTestGanaSetRestEnRango() {
        set.start();
        char rest = set.getServicio().getRestoActual();
        for (int j = 0; j < Set.TOTAL_JUEGOS; j++) {
            if (j % 2 == 0) {
                ganarJuegoRest();
            } else {
                ganarJuegoService();
            }
        }
        int juegos = rest==Set.TENISTA_A ? set.getJuegosA() : set.getJuegosB();

        assertEquals(Set.TOTAL_JUEGOS, juegos);
        assertTrue(set.isGanado());
        assertEquals(rest, set.winner());
    }


    @Test
    void scoreTestRango6_5Service() {
        set.start();
        char serv = set.getServicio().getServicioActual();
        char rest = set.getServicio().getRestoActual();
        ganarJuegoRest();
        for (int i = 0; i < Set.TOTAL_JUEGOS - Set.DIFERENCIA; i++) {
            if (i % 2 == 1) {
                ganarJuegoRest();
            } else {
                ganarJuegoService();
            }
        }
        for (int i = 0; i < Set.TOTAL_JUEGOS; i++) {
            if (i % 2 == 1) {
                ganarJuegoService();
            } else {
                ganarJuegoRest();
            }
        }
        int juegoService = serv==Set.TENISTA_A ? set.getJuegosA() : set.getJuegosB();
        int juegoRest = rest==Set.TENISTA_B ? set.getJuegosB() : set.getJuegosA();
        assertEquals(6, juegoService);
        assertEquals(5,juegoRest);
        assertFalse(set.isGanado());
        assertEquals(' ', set.winner());
    }

    @Test
    void scoreTestRango6_5Rest() {
        set.start();
        char serv = set.getServicio().getServicioActual();
        char rest = set.getServicio().getRestoActual();
        ganarJuegoService();
        for (int i = 0; i < Set.TOTAL_JUEGOS - Set.DIFERENCIA; i++) {
            if (i % 2 == 0) {
                ganarJuegoRest();
            } else {
                ganarJuegoService();
            }
        }
        for (int i = 0; i < Set.TOTAL_JUEGOS; i++) {
            if (i % 2 == 0) {
                ganarJuegoService();
            } else {
                ganarJuegoRest();
            }
        }
        int juegoService = serv==Set.TENISTA_A ? set.getJuegosA() : set.getJuegosB();
        int juegoRest = rest==Set.TENISTA_B ? set.getJuegosB() : set.getJuegosA();

        assertEquals(juegoService, 5);
        assertEquals(juegoRest, 6);
        assertFalse(set.isGanado());
        assertEquals(' ', set.winner());
    }

    @Test
    void scoreTestFueraRangoGanaSetService() {
        set.start();
        char serv = set.getServicio().getServicioActual();
        char rest = set.getServicio().getRestoActual();
        ganarJuegoRest();
        for (int i = 0; i < Set.TOTAL_JUEGOS - Set.DIFERENCIA; i++) {
            if (i % 2 == 1) {
                ganarJuegoRest();
            } else {
                ganarJuegoService();
            }
        }
        for (int i = 0; i < Set.TOTAL_JUEGOS; i++) {
            if (i % 2 == 1) {
                ganarJuegoService();
            } else {
                ganarJuegoRest();
            }
        }
        ganarJuegoRest();
        int juegoService = serv==Set.TENISTA_A ? set.getJuegosA() : set.getJuegosB();
        int juegoRest = rest==Set.TENISTA_B ? set.getJuegosB() : set.getJuegosA();

        assertEquals(juegoService, 7);
        assertEquals(juegoRest, 5);
        assertTrue(set.isGanado());
        assertEquals(serv, set.winner());
    }

    @Test
    void scoreTestFueraRangoGanaSetRest() {
        set.start();
        char serv = set.getServicio().getServicioActual();
        char rest = set.getServicio().getRestoActual();
        ganarJuegoService();
        for (int i = 0; i < Set.TOTAL_JUEGOS - Set.DIFERENCIA; i++) {
            if (i % 2 == 0) {
                ganarJuegoRest();
            } else {
                ganarJuegoService();
            }
        }
        for (int i = 0; i < Set.TOTAL_JUEGOS; i++) {
            if (i % 2 == 0) {
                ganarJuegoService();
            } else {
                ganarJuegoRest();
            }
        }
        ganarJuegoService();

        int juegoService = serv==Set.TENISTA_A ? set.getJuegosA() : set.getJuegosB();
        int juegoRest = rest==Set.TENISTA_B ? set.getJuegosB() : set.getJuegosA();

        assertEquals(juegoService, 5);
        assertEquals(juegoRest, 7);
        assertTrue(set.isGanado());
        assertEquals(rest, set.winner());
    }

    @Test
    void scoreTestExceptionGanado() {
        scoreTestGanaSetServiceEnRango();
        Exception exception = assertThrows(InvalidAttributeException.class, () -> {
            set.score("service");
        });
        String expected = "Este set ya esta ganado";
        String actual = exception.getMessage();
        assertTrue(actual.contains(expected));
    }

    @Test
    void scoreTestTieBreak() {
        set.start();
        for (int i = 0; i < Set.TOTAL_JUEGOS; i++) {
            ganarJuegoService();
            ganarJuegoService();
        }

        assertEquals(6, set.getJuegosA());
        assertEquals(6, set.getJuegosB());
        assertTrue(set.isTieBreak());
        assertFalse(set.isGanado());
        assertEquals(' ', set.winner());
    }

    @Test
    void scoreTestTieBreakWin() {
        set.start();
        char serv = set.getServicio().getServicioActual();
        char rest = set.getServicio().getRestoActual();
        for (int i = 0; i < Set.TOTAL_JUEGOS; i++) {
            ganarJuegoService();
            ganarJuegoService();
        }
        for (int i = 0; i < TieBreak.WIN; i++) {
            set.score("service");
        }
        int juegoService = serv==Set.TENISTA_A ? set.getJuegosA() : set.getJuegosB();
        int juegoRest = rest==Set.TENISTA_B ? set.getJuegosB() : set.getJuegosA();

        assertEquals(6, juegoService);
        assertEquals(7, juegoRest);
        assertTrue(set.isGanado());
        assertEquals(rest, set.winner());
    }
}
