package upm.app.data.models;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import upm.app.data.models.exceptions.InvalidAttributeException;

import static org.junit.jupiter.api.Assertions.*;

public class JuegoTest {
    private Juego juego;

    @BeforeEach
    void before() {
        juego = new Juego();
    }

    @Test
    void startTest() {
        juego.start();
        assertEquals(juego.getPuntosA(), "0");
        assertEquals(juego.getPuntosB(), "0");
    }

    @Test
    void scoreTestTenistaA() {
        boolean gana = juego.score(Set.TENISTA_A);
        assertEquals(juego.getPuntosA(), "15");
        assertEquals(juego.getPuntosB(), "0");
        assertFalse(gana);
    }

    @Test
    void scoreTestTenistaB() {
        boolean gana = juego.score(Set.TENISTA_B);
        assertEquals(juego.getPuntosB(), "15");
        assertEquals(juego.getPuntosA(), "0");
        assertFalse(gana);
    }

    @Test
    void scoreTestGanaA() {
        for (int i = 0; i < Juego.WIN; i++) {
            juego.score(Set.TENISTA_A);
        }
        assertTrue(juego.isGanado());
    }

    @Test
    void scoreTestGanaB() {
        for (int i = 0; i < Juego.WIN; i++) {
            juego.score(Set.TENISTA_B);
        }
        assertTrue(juego.isGanado());
    }

    @Test
    void scoreTestException() {
        scoreTestGanaA();
        Exception exception = assertThrows(InvalidAttributeException.class, () -> {
            juego.score(Set.TENISTA_A);
        });
        String expected = "Este juego ya esta ganado";
        String actual = exception.getMessage();
        assertTrue(actual.contains(expected));
    }

    @Test
    void scoreTestDeuce() {
        for (int i = 0; i < Juego.DEUCE; i++) {
            juego.score(Set.TENISTA_A);
            juego.score(Set.TENISTA_B);
        }
        assertTrue(juego.isDeuce());
    }

    @Test
    void scoreTestADTenistaA() {
        scoreTestDeuce();
        juego.score(Set.TENISTA_A);
        assertFalse(juego.isGanado());
        assertEquals(juego.getPuntosA(), "AD");
    }

    @Test
    void scoreTestADTenistaB() {
        scoreTestDeuce();
        juego.score(Set.TENISTA_B);
        assertFalse(juego.isGanado());
        assertEquals(juego.getPuntosB(), "AD");
    }

    @Test
    void scoreTestADRetorno() {
        scoreTestDeuce();
        juego.score(Set.TENISTA_A);
        juego.score(Set.TENISTA_B);
        assertFalse(juego.isGanado());
        assertEquals(juego.getPuntosA(),"40" );
        assertEquals(juego.getPuntosB(), "40");
    }

    @Test
    void scoreTestADWinTenistaA() {
        scoreTestDeuce();
        juego.score(Set.TENISTA_A);
        juego.score(Set.TENISTA_A);
        assertTrue(juego.isGanado());
    }

    @Test
    void scoreTestADWinTenistaB() {
        scoreTestDeuce();
        juego.score(Set.TENISTA_B);
        juego.score(Set.TENISTA_B);
        assertTrue(juego.isGanado());
    }
}
