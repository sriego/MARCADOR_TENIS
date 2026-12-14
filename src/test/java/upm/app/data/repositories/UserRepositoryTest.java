package upm.app.data.repositories;

import org.junit.jupiter.api.Test;

import upm.app.data.models.User;
import upm.DependencyInjector;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class UserRepositoryTest {
    private UserRepository repositorio = DependencyInjector.getInstace().getRepositorioUser();

    @Test
    void testCreateAndRead() {
        User creado = this.repositorio.create(new User("01234567A", "SR", 123456789, 21, "femenino", "POO24"));
        Optional<User> leido = this.repositorio.read(creado.getId());

        assertTrue(leido.isPresent());
        assertEquals("01234567A", leido.get().getDni());
    }

    @Test
    void testUpdate() {
        User usuario = this.repositorio.read(1).get();
        usuario.setNombreCompleto("Nombre Actualizado");
        this.repositorio.update(usuario);

        Optional<User> actualizado = this.repositorio.read(1);

        assertTrue(actualizado.isPresent());
        assertEquals("Nombre Actualizado", actualizado.get().getNombreCompleto());
    }

    @Test
    void testDelete() {
        User eliminado = repositorio.create(new User("01234567B", "SR", 123456789, 21, "femenino", "POO24"));
        repositorio.deleteById(eliminado.getId());
        assertTrue(repositorio.read(eliminado.getId()).isEmpty());

    }

    @Test
    void testFindAll() {
        List<User> lista = repositorio.findAll();
        assertEquals(3, lista.size());
    }

    @Test
    void testFindByDni() {
        Optional<User> encontrado = repositorio.findByDni("12345678A");
        Optional<User> noEncontrado = repositorio.findByDni("noExiste");

        assertTrue(encontrado.isPresent());
        assertEquals("12345678A", encontrado.get().getDni());
        assertTrue(noEncontrado.isEmpty());
    }
}
