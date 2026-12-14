package upm.app.data.repositories;

import upm.app.data.models.Court;
import upm.DependencyInjector;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CourtRepositoryTest {
    private CourtRepository repositorio = DependencyInjector.getInstace().getRepositorioPista();

    @Test
    void testCreateAndRead() {
        Court creada = this.repositorio.create(new Court("Pista 1", "Calle 1", true));
        Optional<Court> leida = this.repositorio.read(creada.getId());

        assertTrue(leida.isPresent());
        assertEquals("Pista 1", leida.get().getNombre());
    }

    @Test
    void testUpdate() {
        Court pista = this.repositorio.read(1).get();
        pista.setDireccion("Direccion Actualizada");
        this.repositorio.update(pista);

        Optional<Court> actualizado = this.repositorio.read(1);

        assertTrue(actualizado.isPresent());
        assertEquals("Direccion Actualizada", actualizado.get().getDireccion());
    }

    @Test
    void testDelete() {
        Court eliminado = repositorio.create(new Court("Pista Eliminada", "Calle 1", false));
        repositorio.deleteById(eliminado.getId());
        assertTrue(repositorio.read(eliminado.getId()).isEmpty());

    }

    @Test
    void testFindAll() {
        List<Court> lista = repositorio.findAll();
        assertEquals(3, lista.size());
    }

    @Test
    void testFindByNombre() {
        Optional<Court> encontrado = repositorio.findByNombre("Pista 1");
        Optional<Court> noEncontrado = repositorio.findByNombre("noExiste");

        assertTrue(encontrado.isPresent());
        assertEquals("Pista 1", encontrado.get().getNombre());
        assertTrue(noEncontrado.isEmpty());
    }
}
