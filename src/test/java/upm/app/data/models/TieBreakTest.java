package upm.app.data.models;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import upm.app.data.models.exceptions.InvalidAttributeException;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TieBreakTest {
    TieBreak tie;

    @BeforeEach
    void before() {
        tie = new TieBreak();
    }

    @Test
    void scoreTestTenistaA() {
        tie.score(Set.TENISTA_A);
        assertEquals(tie.getPuntosA(), "1");
        assertEquals(tie.getPuntosB(), "0");
        assertFalse(tie.isGanado());
    }

    @Test
    void scoreTestTenistaB() {
        tie.score(Set.TENISTA_B);
        assertEquals(tie.getPuntosB(), "1");
        assertEquals(tie.getPuntosA(), "0");
        assertFalse(tie.isGanado());
    }

    @Test
    void scoreTestGanaA() {
        for (int i = 0; i < TieBreak.WIN; i++) {
            tie.score(Set.TENISTA_A);
        }
        assertTrue(tie.isGanado());
    }

    @Test
    void scoreTestGanaB() {
        for (int i = 0; i < TieBreak.WIN; i++) {
            tie.score(Set.TENISTA_B);
        }
        assertTrue(tie.isGanado());
    }

    @Test
    void scoreTestException() {
        scoreTestGanaA();
        Exception exception = assertThrows(InvalidAttributeException.class, () -> {
            tie.score(Set.TENISTA_A);
        });
        String expected = "Este juego ya esta ganado.";
        String actual = exception.getMessage();
        assertTrue(actual.contains(expected));
    }
}
