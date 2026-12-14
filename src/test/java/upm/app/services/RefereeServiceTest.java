package upm.app.services;

import org.junit.jupiter.api.Test;
import upm.DependencyInjector;
import upm.app.data.models.Referee;
import upm.app.data.repositories.RefereeRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class RefereeServiceTest {
    private final RefereeRepository repositorio;
    private final RefereeService servicio;

    public RefereeServiceTest() {
        repositorio = DependencyInjector.getInstace().getRepositorioArbitro();
        servicio = DependencyInjector.getInstace().getServicioArbitro();
    }

    @Test
    void testCreate() {
        servicio.create(new Referee("01234567R", "AR", 2346789, 32, "masculino", "POO24", 51, "nacional"));
        assertTrue(repositorio.findByCodigo(51).isPresent());
    }

    @Test
    void testDelete() {
        servicio.delete(27);

        Optional<Referee> eliminadoRepositorio = repositorio.findByCodigo(27);

        assertTrue(eliminadoRepositorio.isEmpty());
        assertTrue(repositorio.findByCodigo(27).isEmpty());
    }

    @Test
    void testFindAll() {
        List<Referee> lista = servicio.findAll();
        assertEquals(3, lista.size());
    }
}
