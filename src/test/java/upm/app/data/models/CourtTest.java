package upm.app.data.models;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import upm.app.data.models.exceptions.InvalidAttributeException;

import static org.junit.jupiter.api.Assertions.*;

public class CourtTest {
    private Court pista;

    @BeforeEach
    void before() {
        pista = new Court("Pista 1", "Calle", true);
    }

    @Test
    void testCourt() {
        assertEquals("Pista 1", pista.getNombre());
        assertEquals("Calle", pista.getDireccion());
        assertTrue(pista.isCubierto());
    }

    @Test
    void testSetNombre_Nulo() {
        Exception exception = assertThrows(InvalidAttributeException.class, () -> {
            pista.setNombre(" ");
        });
        String expected = "Este campo es obligatorio.";
        String actual = exception.getMessage();
        assertTrue(actual.contains(expected));
    }

    @Test
    void testSetNombre_Adecuado() {
        pista.setNombre("Pista 2");
        assertEquals("Pista 2", pista.getNombre());
    }


}
