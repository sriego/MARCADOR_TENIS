package upm.app.data.models;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import upm.app.data.models.exceptions.InvalidAttributeException;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

public class MatchTest {
    private Match partido;
    private final User usuario1 = new User("01234567A", "tenista 1", 123456789, 20, "FEMENINO", "tenista 1");
    private final User usuario2 = new User("01234567B", "tenista 2", 234567890, 30, "MASCULINO", "tenista 2");
    private final User usuarioFuera = new User("00123456F", "tenista Fuera", 123456789, 20, "FEMENINO", "tenista 1");
    private final Court pista = new Court("Pista 1", "Calle", true);

    @BeforeEach
    void before() {
        partido = new Match("Partido Prueba", usuario1, usuario2, pista, LocalDateTime.of(2024, 7, 6, 12,45));
    }

    @Test
    void testMatch() {
        assertEquals("Partido Prueba", partido.getNombre());
        assertEquals(usuario1, partido.getTenistaA());
        assertEquals(usuario2, partido.getTenistaB());
        assertEquals(pista, partido.getPista());
        assertEquals(LocalDateTime.of(2024, 7, 6, 12,45), partido.getFecha());
        assertNull(partido.getGanador());
    }

    @Test
    void testSetNombre_Nulo() {
        Exception exception = assertThrows(InvalidAttributeException.class, () -> {
            partido.setNombre(" ");
        });
        String expected = "Este campo es obligatorio.";
        String actual = exception.getMessage();
        assertTrue(actual.contains(expected));
    }

    @Test
    void testSetNombre_Adecuado() {
        partido.setNombre("Partido Prueba");
        assertEquals("Partido Prueba", partido.getNombre());
    }

    @Test
    void testSetTenistaA_Iguales() {
        Exception exception = assertThrows(InvalidAttributeException.class, () -> {
            partido.setTenistaA(usuario2);
        });
        String expected = "No pueden ser el mismo tenista.";
        String actual = exception.getMessage();
        assertTrue(actual.contains(expected));
    }

    @Test
    void testSetTenistaB_Iguales() {
        Exception exception = assertThrows(InvalidAttributeException.class, () -> {
            partido.setTenistaB(usuario1);
        });
        String expected = "No pueden ser el mismo tenista.";
        String actual = exception.getMessage();
        assertTrue(actual.contains(expected));
    }

    @Test
    void testStart() {
        partido.start();
        assertNotNull(partido.getSets()[0]);
    }
    @Test
    void scoreTest_ganaJuegoService() {
        partido.start();
        char serv = partido.getSets()[0].getServicio().getServicioActual();

        for (int i = 0; i < Juego.WIN; i++) {
            partido.score("service");
        }
        assertEquals(serv, partido.getSets()[0].getServicio().getRestoActual());
        assertEquals(0, partido.totalSets(serv));
    }
    @Test
    void scoreTest_ganaJuegoRest() {
        partido.start();
        char rest = partido.getSets()[0].getServicio().getRestoActual();

        for (int i = 0; i < Juego.WIN; i++) {
            partido.score("rest");
        }
        assertEquals(rest, partido.getSets()[0].getServicio().getServicioActual());
        assertEquals(0, partido.totalSets(rest));
    }

    private void ganarJuegoService() {
        for (int i = 0; i < Juego.WIN; i++) {
            partido.score("service");
        }
    }

    private void ganarJuegoRest() {
        for (int i = 0; i < Juego.WIN; i++) {
            partido.score("rest");
        }
    }

    @Test
    void scoreTest_ganaSetService() {
        partido.start();
        char serv = partido.getSets()[0].getServicio().getServicioActual();
        for (int j = 0; j < Set.TOTAL_JUEGOS; j++) {
            if (j % 2 == 0) {
                ganarJuegoService();
            } else {
                ganarJuegoRest();
            }
        }

        assertNotNull(partido.getSets()[partido.setActual()]);
        assertFalse(partido.isGanado());
        assertEquals(1, partido.totalSets(serv));
    }

    @Test
    void scoreTest_ganaSetRest() {
        partido.start();
        char rest = partido.getSets()[0].getServicio().getRestoActual();
        for (int j = 0; j < Set.TOTAL_JUEGOS; j++) {
            if (j % 2 == 1) {
                ganarJuegoService();
            } else {
                ganarJuegoRest();
            }
        }

        assertNotNull(partido.getSets()[partido.setActual()]);
        assertFalse(partido.isGanado());
        assertEquals(1, partido.totalSets(rest));
    }

    @Test
    void scoreTest_Resultado1_1() {
        partido.start();
        char serv = partido.getSets()[0].getServicio().getServicioActual();
        char rest = partido.getSets()[0].getServicio().getRestoActual();

        for (int j = 0; j < Set.TOTAL_JUEGOS; j++) {
            if (j % 2 == 1) {
                ganarJuegoService();
            } else {
                ganarJuegoRest();
            }
        }
        for (int j = 0; j < Set.TOTAL_JUEGOS; j++) {
            if (j % 2 == 0) {
                ganarJuegoService();
            } else {
                ganarJuegoRest();
            }
        }

        assertNotNull(partido.getSets()[partido.setActual()]);
        assertFalse(partido.isGanado());
        assertEquals(1, partido.totalSets(rest));
        assertEquals(1, partido.totalSets(serv));
    }

    @Test
    void scoreTest_Service2_Rest1() {
        partido.start();
        char serv = partido.getSets()[0].getServicio().getServicioActual();
        char rest = partido.getSets()[0].getServicio().getRestoActual();

        for (int j = 0; j < Set.TOTAL_JUEGOS; j++) {
            if (j % 2 == 1) {
                ganarJuegoService();
            } else {
                ganarJuegoRest();
            }
        }

        for (int j = 0; j < Set.TOTAL_JUEGOS; j++) {
            if (j % 2 == 0) {
                ganarJuegoService();
            } else {
                ganarJuegoRest();
            }
        }

        for (int j = 0; j < Set.TOTAL_JUEGOS; j++) {
            if (j % 2 == 0) {
                ganarJuegoService();
            } else {
                ganarJuegoRest();
            }
        }

        assertNotNull(partido.getSets()[partido.setActual()]);
        assertEquals(2, partido.setActual());
        assertTrue(partido.isGanado());
        assertEquals(1, partido.totalSets(rest));
        assertEquals(2, partido.totalSets(serv));
    }
    @Test
    void scoreTest_Service1_Rest2() {
        partido.start();
        char serv = partido.getSets()[0].getServicio().getServicioActual();
        char rest = partido.getSets()[0].getServicio().getRestoActual();

        for (int j = 0; j < Set.TOTAL_JUEGOS; j++) {
            if (j % 2 == 1) {
                ganarJuegoService();
            } else {
                ganarJuegoRest();
            }
        }

        for (int j = 0; j < Set.TOTAL_JUEGOS; j++) {
            if (j % 2 == 0) {
                ganarJuegoService();
            } else {
                ganarJuegoRest();
            }
        }

        for (int j = 0; j < Set.TOTAL_JUEGOS; j++) {
            if (j % 2 == 1) {
                ganarJuegoService();
            } else {
                ganarJuegoRest();
            }
        }

        assertNotNull(partido.getSets()[partido.setActual()]);
        assertEquals(2, partido.setActual());
        assertTrue(partido.isGanado());
        assertEquals(2, partido.totalSets(rest));
        assertEquals(1, partido.totalSets(serv));
    }

    @Test
    void scoreTest_Service2_Rest0() {
        partido.start();
        char serv = partido.getSets()[0].getServicio().getServicioActual();
        char rest = partido.getSets()[0].getServicio().getRestoActual();

        for (int j = 0; j < Set.TOTAL_JUEGOS; j++) {
            if (j % 2 == 0) {
                ganarJuegoService();
            } else {
                ganarJuegoRest();
            }
        }

        for (int j = 0; j < Set.TOTAL_JUEGOS; j++) {
            if (j % 2 == 0) {
                ganarJuegoService();
            } else {
                ganarJuegoRest();
            }
        }

        assertNotNull(partido.getSets()[partido.setActual()]);
        assertEquals(1, partido.setActual());
        assertTrue(partido.isGanado());
        assertEquals(0, partido.totalSets(rest));
        assertEquals(2, partido.totalSets(serv));
    }
    @Test
    void scoreTest_Service0_Rest2() {
        partido.start();
        char serv = partido.getSets()[0].getServicio().getServicioActual();
        char rest = partido.getSets()[0].getServicio().getRestoActual();

        for (int j = 0; j < Set.TOTAL_JUEGOS; j++) {
            if (j % 2 == 1) {
                ganarJuegoService();
            } else {
                ganarJuegoRest();
            }
        }

        for (int j = 0; j < Set.TOTAL_JUEGOS; j++) {
            if (j % 2 == 1) {
                ganarJuegoService();
            } else {
                ganarJuegoRest();
            }
        }

        assertNotNull(partido.getSets()[partido.setActual()]);
        assertEquals(1, partido.setActual());
        assertTrue(partido.isGanado());
        assertEquals(2, partido.totalSets(rest));
        assertEquals(0, partido.totalSets(serv));
    }
    @Test
    void testScoreGanado() {
        scoreTest_Service0_Rest2();
        Exception exception = assertThrows(InvalidAttributeException.class, () -> {
            partido.score("service");
        });
        String expected = "Partido terminado.";
        String actual = exception.getMessage();
        assertTrue(actual.contains(expected));
    }
}