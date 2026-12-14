package upm.app.services;

import org.junit.jupiter.api.Test;

import upm.app.data.models.Court;
import upm.app.data.repositories.CourtRepository;
import upm.DependencyInjector;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class CourtServiceTest {
    private final CourtRepository repositorio;
    private final CourtService servicio;

    public CourtServiceTest() {
        this.repositorio = DependencyInjector.getInstace().getRepositorioPista();
        this.servicio = DependencyInjector.getInstace().getServicioPista();
    }

    @Test
    void testCreate() {
        this.servicio.create(new Court("Pista Creada", "Calle 1", false));
        assertTrue(this.repositorio.findByNombre("Pista Creada").isPresent());
    }

    @Test
    void testDelete() {
        this.servicio.delete("Pista Creada");
        Optional<Court> eliminadoRepositorio = this.repositorio.findByNombre("Pista Creada");

        assertTrue(eliminadoRepositorio.isEmpty());
        assertTrue(this.repositorio.findByNombre("Pista Creada").isEmpty());
    }

    @Test
    void testFindAll() {
        List<Court> lista = this.servicio.findAll();
        assertEquals(3, lista.size());
    }

}
