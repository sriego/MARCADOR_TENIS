package upm.app.data.repositories;

import org.junit.jupiter.api.Test;
import upm.DependencyInjector;
import upm.app.data.models.Referee;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class RefereeRepositoryTest {
    private RefereeRepository repositorio = DependencyInjector.getInstace().getRepositorioArbitro();

    @Test
    void testCreateAndRead() {
        Referee creado = this.repositorio.create(new Referee("01234567R", "AR", 2346789, 32, "masculino", "POO24", 51, "nacional"));
        Optional<Referee> leido = this.repositorio.read(creado.getId());

        assertTrue(leido.isPresent());
        assertEquals("01234567R", leido.get().getDni());
    }

    @Test
    void testUpdate() {
        Referee arbitro = this.repositorio.read(1).get();
        arbitro.setNombreCompleto("Nombre Actualizado");
        this.repositorio.update(arbitro);

        Optional<Referee> actualizado = this.repositorio.read(1);

        assertTrue(actualizado.isPresent());
        assertEquals("Nombre Actualizado", actualizado.get().getNombreCompleto());
    }

    @Test
    void testDelete() {
        Referee eliminado = repositorio.create(new Referee("01234567R", "AR", 2346789, 32, "masculino", "POO24", 51, "nacional"));
        repositorio.deleteById(eliminado.getId());
        assertTrue(repositorio.read(eliminado.getId()).isEmpty());

    }

    @Test
    void testFindAll() {
        List<Referee> lista = repositorio.findAll();
        assertEquals(3, lista.size());
    }

    @Test
    void testFindByCodigo() {
        Optional<Referee> encontrado = repositorio.findByCodigo(27);
        Optional<Referee> noEncontrado = repositorio.findByCodigo(-1);

        assertTrue(encontrado.isPresent());
        assertEquals(27, encontrado.get().getCodigo());
        assertTrue(noEncontrado.isEmpty());
    }
}
