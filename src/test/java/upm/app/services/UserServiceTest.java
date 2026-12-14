package upm.app.services;

import org.junit.jupiter.api.Test;

import upm.app.data.models.User;
import upm.app.data.repositories.UserRepository;
import upm.DependencyInjector;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class UserServiceTest {
    private final UserRepository repositorio;
    private final UserService servicio;

    public UserServiceTest() {
        repositorio = DependencyInjector.getInstace().getRepositorioUser();
        servicio = DependencyInjector.getInstace().getServicioUser();
    }

    @Test
    void testCreate() {
        servicio.create(new User("01234569A", "SR", 123456789, 25, "femenino", "POO24"));
        assertTrue(repositorio.findByDni("01234569A").isPresent());
    }

    @Test
    void testDelete() {

        servicio.delete("01234569A");

        Optional<User> eliminadoRepositorio = repositorio.findByDni("01234569A");

        assertTrue(eliminadoRepositorio.isEmpty());
        assertTrue(repositorio.findByDni("01234569A").isEmpty());
    }

    @Test
    void testFindAll() {
        List<User> lista = servicio.findAll();
        assertEquals(3, lista.size());
    }
}
