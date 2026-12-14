package upm.app.data.repositories;

import org.junit.jupiter.api.Test;

import upm.DependencyInjector;
import upm.app.data.models.Match;
import upm.app.data.models.User;
import upm.app.data.models.Court;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MatchRepositoryTest {
    private MatchRepository repositorio = DependencyInjector.getInstace().getRepositorioPartido();
    private final User usuario1 = new User("12345678A", "tenista 1", 123456789, 20, "FEMENINO", "tenista 1");
    private final User usuario2 = new User("12345678B", "tenista 2", 123456789, 20, "FEMENINO", "tenista 2");
    private final Court pista = new Court("Pista 1", "Calle", true);

    @Test
    void testCreateAndRead() {
        Match creado = this.repositorio.create(new Match("Partido Prueba", usuario1, usuario2, pista, LocalDateTime.of(2024, 7, 6, 12, 45)));
        Optional<Match> leida = this.repositorio.read(creado.getId());

        assertTrue(leida.isPresent());
        assertEquals("Partido Prueba", leida.get().getNombre());
    }

    @Test
    void testUpdate() {
        Match partido = this.repositorio.read(1).get();
        partido.setFecha(LocalDateTime.of(2024, 02, 23,12,45));
        this.repositorio.update(partido);

        Optional<Match> actualizado = this.repositorio.read(1);

        assertTrue(actualizado.isPresent());
        assertEquals(LocalDate.of(2024, 02, 23), actualizado.get().getFecha());
    }

    @Test
    void testDelete() {
        Match eliminado = repositorio.create(new Match("Partido Prueba", usuario1, usuario2, pista, LocalDateTime.of(2024, 7, 6, 12, 45)));
        repositorio.deleteById(eliminado.getId());
        assertTrue(repositorio.read(eliminado.getId()).isEmpty());

    }

    @Test
    void testFindAll() {
        List<Match> lista = repositorio.findAll();
        assertEquals(3, lista.size());
    }

    @Test
    void testFindByNombre() {
        Optional<Match> encontrado = repositorio.findByNombre("Partido 1");
        Optional<Match> noEncontrado = repositorio.findByNombre("noExiste");

        assertTrue(encontrado.isPresent());
        assertEquals("Partido 1", encontrado.get().getNombre());
        assertTrue(noEncontrado.isEmpty());
    }
}
