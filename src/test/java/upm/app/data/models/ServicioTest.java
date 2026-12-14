package upm.app.data.models;

import org.junit.jupiter.api.Test;
import upm.app.data.models.exceptions.InvalidAttributeException;

import static org.junit.jupiter.api.Assertions.*;

public class ServicioTest {
    @Test
    void fromStringTestService() {
        Servicio serv = Servicio.fromString("service");
        assertEquals(serv, Servicio.SERVICE);
    }

    @Test
    void fromStringTestRest() {
        Servicio serv = Servicio.fromString("rest");
        assertEquals(serv, Servicio.REST);
    }

    @Test
    void fromStringTestExcepcion() {
        Exception exception = assertThrows(InvalidAttributeException.class, () -> {
            Servicio.fromString("otro");
        });
        String expected = "No has puesto una palabra valida.";
        String actual = exception.getMessage();
        assertTrue(actual.contains(expected));
    }

    @Test
    void esServicio() {
        assertTrue(Servicio.fromString("service").esService());
        assertFalse(Servicio.fromString("rest").esService());
    }
}
