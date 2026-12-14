package upm.app.data.models;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import upm.app.data.models.exceptions.InvalidAttributeException;

import static org.junit.jupiter.api.Assertions.*;

public class UserTest {
    private User usuario;

    @BeforeEach
    void before() {
        usuario = new User("12345678A", "Silvia Riego", 123456789, 20, "FEMENINO", "POO2024");
    }

    @Test
    void testUser() {
        assertEquals("12345678A", usuario.getDni());
        assertEquals("Silvia Riego", usuario.getNombreCompleto());
        assertEquals(123456789, usuario.getTelefono());
        assertEquals(20, usuario.getEdad());
        assertEquals(Sexo.FEMENINO, usuario.getSexo());
        assertEquals("POO2024", usuario.getPassword());
        assertEquals(Rol.JUGADOR, usuario.getRol());
    }

    @Test
    void testSetDni_Nulo() {
        Exception exception = assertThrows(InvalidAttributeException.class, () -> {
            usuario.setDni(null);
        });
        String expected = "Este campo es obligatorio.";
        String actual = exception.getMessage();
        assertTrue(actual.contains(expected));
    }

    @Test
    void testSetDni_Vacio() {
        Exception exception = assertThrows(InvalidAttributeException.class, () -> {
            usuario.setDni(" ");
        });
        String expected = "Este campo es obligatorio.";
        String actual = exception.getMessage();
        assertTrue(actual.contains(expected));
    }

    @Test
    void testSetDni_Adecuado() {
        usuario.setDni("87654321B");
        assertEquals("87654321B", usuario.getDni());
    }


    @Test
    void testSetEdad_Menor() {
        Exception exception = assertThrows(InvalidAttributeException.class, () -> {
            usuario.setEdad(11);
        });
        String expected = "Tienes que tener como minimo" + User.MIN_EDAD + "años";
        String actual = exception.getMessage();
        assertTrue(actual.contains(expected));
    }

    @Test
    void testSetEdad_Mayor() {
        Exception exception = assertThrows(InvalidAttributeException.class, () -> {
            usuario.setEdad(80);
        });
        String expected = "Tienes que tener como maximo" + User.MAX_EDAD + "años";
        String actual = exception.getMessage();
        assertTrue(actual.contains(expected));
    }

    @Test
    void testSetEdad_Adecuada() {
        usuario.setEdad(30);
        assertEquals(30, usuario.getEdad());
    }

    @Test
    void testSetSexo_Inadecuado() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            usuario.setSexo("otro");
        });
        String expected = "Este sexo no es admitido";
        String actual = exception.getMessage();
        assertTrue(actual.contains(expected));
    }

    @Test
    void testSetSexo_Femenino() {
        usuario.setSexo("femenino");
        assertEquals(Sexo.FEMENINO, usuario.getSexo());
    }

    @Test
    void testSetSexo_Masculino() {
        usuario.setSexo("masculino");
        assertEquals(Sexo.MASCULINO, usuario.getSexo());
    }

}
