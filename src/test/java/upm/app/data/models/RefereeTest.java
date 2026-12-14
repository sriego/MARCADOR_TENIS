package upm.app.data.models;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import upm.app.data.models.exceptions.InvalidAttributeException;

import static org.junit.jupiter.api.Assertions.*;

public class RefereeTest {
    private Referee arbitro;

    @BeforeEach
    void before() {
        arbitro = new Referee("12345678A", "Silvia Riego", 123456789, 20, "FEMENINO", "POO2024", 51, "nacional");
    }

    @Test
    void testUser() {
        assertEquals("12345678A", arbitro.getDni());
        assertEquals("Silvia Riego", arbitro.getNombreCompleto());
        assertEquals(123456789, arbitro.getTelefono());
        assertEquals(20, arbitro.getEdad());
        assertEquals(Sexo.FEMENINO, arbitro.getSexo());
        assertEquals("POO2024", arbitro.getPassword());
        assertEquals(Rol.REFEREE, arbitro.getRol());
        assertEquals(51, arbitro.getCodigo());
        assertEquals("nacional", arbitro.getCategoria());
    }

    @Test
    void testSetCodigo_Nulo() {
        Exception exception = assertThrows(InvalidAttributeException.class, () -> {
            arbitro.setCodigo(null);
        });
        String expected = "Este campo es obligatorio.";
        String actual = exception.getMessage();
        assertTrue(actual.contains(expected));
    }

    @Test
    void testSetCodigo_Adecuado() {
        arbitro.setCodigo(23);
        assertEquals(23, arbitro.getCodigo());
    }
}
