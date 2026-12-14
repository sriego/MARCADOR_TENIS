package upm.app.services;

import org.junit.jupiter.api.Test;

import upm.app.console.exceptions.BadRequestException;
import upm.app.data.models.*;
import upm.app.data.repositories.CourtRepository;
import upm.app.data.repositories.MatchRepository;
import upm.app.data.repositories.UserRepository;
import upm.DependencyInjector;
import upm.app.services.exceptions.NotFoundException;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MatchServiceTest {
    private final UserRepository repositorioUsuario;
    private final CourtRepository repositorioPistas;
    private final MatchRepository repositorioPartidos;
    private final MatchService servicioPartidos;

    public MatchServiceTest() {
        repositorioUsuario = DependencyInjector.getInstace().getRepositorioUser();
        repositorioPistas = DependencyInjector.getInstace().getRepositorioPista();
        repositorioPartidos = DependencyInjector.getInstace().getRepositorioPartido();
        servicioPartidos = DependencyInjector.getInstace().getServicioPartido();

    }

    @Test
    void testCreateAdecuado() {
        this.servicioPartidos.create("Partido Prueba", "12345678A", "12345678B", "Pista 1", LocalDateTime.of(2024, 5, 27, 16,30));
        assertTrue(this.repositorioPartidos.findByNombre("Partido Prueba").isPresent());
        assertTrue(this.repositorioUsuario.findByDni("12345678A").isPresent());
        assertTrue(this.repositorioUsuario.findByDni("12345678B").isPresent());
        assertTrue(this.repositorioPistas.findByNombre("Pista 1").isPresent());
    }

    @Test
    void testCreateUsuario1NoEnElSistema() {
        Exception exception = assertThrows(NotFoundException.class, () -> {
            servicioPartidos.create("Partido", "No-Dni", "12345678B", "Pista 1", LocalDateTime.of(2024, 5, 27, 14,20));
        });
        String expected = "No se ha encontrado tenista";
        String actual = exception.getMessage();
        assertTrue(actual.contains(expected));

    }

    @Test
    void testCreateUsuario2NoEnElSistema() {
        Exception exception = assertThrows(NotFoundException.class, () -> {
            servicioPartidos.create("Partido", "12345678A", "No-Dni", "Pista 1", LocalDateTime.of(2024, 5, 27, 12,45));
        });
        String expected = "No se ha encontrado tenista";
        String actual = exception.getMessage();
        assertTrue(actual.contains(expected));

    }

    @Test
    void testCreatePistaNoEnElSistema() {
        Exception exception = assertThrows(NotFoundException.class, () -> {
            servicioPartidos.create("PartidoNoPista", "12345678A", "12345678B", "No-Pista", LocalDateTime.of(2024, 5, 27, 12,45));
        });
        String expected = "No se ha encontrado pista";
        String actual = exception.getMessage();
        assertTrue(actual.contains(expected));
    }


    @Test
    void testFindAll() {
        Match p1 = servicioPartidos.create("P", "12345678A", "12345678B", "Pista 1", LocalDateTime.of(2024,12,14,12,45));
        List<Match> lista = servicioPartidos.findAll();
        assertFalse(lista.isEmpty());
        assertTrue(lista.contains(p1));
    }
    @Test
    void startTestExcepcion() {
        Exception exception = assertThrows(NotFoundException.class, () -> {
            servicioPartidos.start(-7);
        });
        String expected = "Este partido no existe.";
        String actual = exception.getMessage();
        assertTrue(actual.contains(expected));
    }
    @Test
    void startTest(){
        servicioPartidos.start(1);
        //assertNotNull(repositorioPartidos.read(1).get().getMarcador().getServicio());
    }
    @Test
    void readTestExcepcion(){
        Exception exception = assertThrows(NotFoundException.class, () -> {
            servicioPartidos.read(-7);
        });
        String expected = "Este partido no existe.";
        String actual = exception.getMessage();
        assertTrue(actual.contains(expected));
    }
    @Test
    void readTest(){
        Match partido = servicioPartidos.read(1);
        assertEquals(1, partido.getId());
    }
    @Test
    void scoreTest_ganaJuegoService() {
        servicioPartidos.start(2);
        char serv = servicioPartidos.read(2).getServicioActual() == servicioPartidos.read(2).getTenistaA()? Set.TENISTA_A : Set.TENISTA_B;
        for (int i = 0; i < Juego.WIN; i++) {
            servicioPartidos.score(2, "service");
        }
        assertEquals(servicioPartidos.read(2).totalSets(serv), 0);
    }

    @Test
    void scoreTest_ganaJuegoRest() {
        servicioPartidos.start(2);
        char rest = servicioPartidos.read(2).getServicioActual() == servicioPartidos.read(2).getTenistaA()? Set.TENISTA_B : Set.TENISTA_A;
        for (int i = 0; i < Juego.WIN; i++) {
            servicioPartidos.score(2,"rest");
        }
        assertEquals(servicioPartidos.read(2).totalSets(rest), 0);
    }

    @Test
    void scoreTest_ganaSetPrimerServicio() {
        servicioPartidos.start(1);
        char serv = servicioPartidos.read(1).getServicioActual() == servicioPartidos.read(1).getTenistaA()? Set.TENISTA_A : Set.TENISTA_B;;
        for (int j = 0; j < Set.TOTAL_JUEGOS; j++) {
            if (j % 2 == 0) {
                for (int i = 0; i < Juego.WIN; i++) {
                    servicioPartidos.score(1,"service");
                }
            } else {
                for (int i = 0; i < Juego.WIN; i++) {
                    servicioPartidos.score(1,"rest");
                }
            }
        }
        int setService = servicioPartidos.read(1).totalSets(serv);
        assertEquals(1, setService);
        assertEquals(1, servicioPartidos.read(1).setActual());
    }

    @Test
    void scoreTest_ganaSetPrimerResto() {
        servicioPartidos.start(3);
        char rest = servicioPartidos.read(3).getServicioActual() == servicioPartidos.read(3).getTenistaA()? Set.TENISTA_B : Set.TENISTA_A;
        for (int j = 0; j < Set.TOTAL_JUEGOS; j++) {
            if (j % 2 == 0) {
                for (int i = 0; i < Juego.WIN; i++) {
                    servicioPartidos.score(3,"rest");
                }
            } else {
                for (int i = 0; i < Juego.WIN; i++) {
                    servicioPartidos.score(3, "service");
                }
            }
        }
        int setRest = servicioPartidos.read(3).totalSets(rest);
        assertEquals(1, setRest);
        assertEquals(1, servicioPartidos.read(3).setActual());
    }

    @Test
    void scoreTest_ganaPartidoPrimerServicio() {
        servicioPartidos.start(1);
        char serv = servicioPartidos.read(1).getServicioActual() == servicioPartidos.read(1).getTenistaA()? Set.TENISTA_A : Set.TENISTA_B;
        for (int k = 0; k < Match.SETS_NECESARIO; k++) {
            for (int j = 0; j < Set.TOTAL_JUEGOS; j++) {
                if (j % 2 == 0) {
                    for (int i = 0; i < Juego.WIN; i++) {
                        servicioPartidos.score(1,"service");
                    }
                } else {
                    for (int i = 0; i < Juego.WIN; i++) {
                        servicioPartidos.score(1,"rest");
                    }
                }
            }
        }

        int setService = servicioPartidos.read(1).totalSets(serv);
        assertEquals(2, setService);
        assertTrue(servicioPartidos.read(1).isGanado());
    }

    @Test
    void testBrokenCourtNoPista(){
        Exception exception = assertThrows(NotFoundException.class, () -> {
            servicioPartidos.brokenCourt("No-Pista");
        });
        String expected = "No se ha encontrado pista.";
        String actual = exception.getMessage();
        assertTrue(actual.contains(expected));
    }
    @Test
    void testBrokenCourtSoloExistePistaRota(){
        for (Court pista : repositorioPistas.findAll()){
            repositorioPistas.deleteById(pista.getId());
        }
        repositorioPistas.create(new Court("Pista Rota", "Calle 1", true));

        Exception exception = assertThrows(BadRequestException.class, () -> {
            servicioPartidos.brokenCourt("Pista Rota");
        });
        String expected = "No hay mas pistas a las que recolocar.";
        String actual = exception.getMessage();
        assertTrue(actual.contains(expected));
    }
    @Test
    void testBrokenCourtAdecuado(){
        for (Court pista : repositorioPistas.findAll()){
            repositorioPistas.deleteById(pista.getId());
        }

        repositorioPistas.create(new Court("Pista Rota", "Calle 1", true));
        servicioPartidos.create("PRoto1", "12345678A", "12345678B", "Pista Rota", LocalDateTime.of(2024, 12,10, 9, 20));
        servicioPartidos.create("PRoto2", "12345678A", "12345678B", "Pista Rota", LocalDateTime.of(2024, 12,10, 14, 45));
        servicioPartidos.create("PRoto3", "12345678A", "12345678B", "Pista Rota", LocalDateTime.of(2024, 12,10, 17, 30));
        servicioPartidos.create("PRoto4", "12345678A", "12345678B", "Pista Rota", LocalDateTime.of(2024, 12,14, 18, 35));
        servicioPartidos.create("PRoto5", "12345678A", "12345678B", "Pista Rota", LocalDateTime.of(2024, 12,14, 18, 35));
        servicioPartidos.create("PRoto6", "12345678A", "12345678B", "Pista Rota", LocalDateTime.of(2024, 12,14, 18, 35));
        servicioPartidos.create("PRoto7", "12345678A", "12345678B", "Pista Rota", LocalDateTime.of(2024, 12,14, 18, 35));

        repositorioPistas.create(new Court("Pista Nueva1", "Calle 1", true));
        servicioPartidos.create("P1", "12345678A", "12345678B", "Pista Nueva1", LocalDateTime.of(2024, 12,11, 8, 0));
        servicioPartidos.create("P2", "12345678A", "12345678B", "Pista Nueva1", LocalDateTime.of(2024, 12,11, 17, 0));
        servicioPartidos.create("P3", "12345678A", "12345678B", "Pista Nueva1", LocalDateTime.of(2024, 12,12, 12, 0));
        servicioPartidos.create("P4", "12345678A", "12345678B", "Pista Nueva1", LocalDateTime.of(2024, 12,12, 16, 0));

        repositorioPistas.create(new Court("Pista Nueva2", "Calle 1", true));

        repositorioPistas.create(new Court("Pista Nueva3", "Calle 1", true));
        servicioPartidos.create("P5", "12345678A", "12345678B", "Pista Nueva3", LocalDateTime.of(2024, 12,11, 8, 30));
        servicioPartidos.create("P6", "12345678A", "12345678B", "Pista Nueva3", LocalDateTime.of(2024, 12,11, 14, 0));
        servicioPartidos.create("P7", "12345678A", "12345678B", "Pista Nueva3", LocalDateTime.of(2024, 12,11, 20, 0));

        servicioPartidos.brokenCourt("Pista Rota");

        assertEquals("Pista Nueva1", repositorioPartidos.findByNombre("PRoto1").get().getPista().getNombre());
        assertEquals(LocalDateTime.of(2024, 12,11, 11, 0), repositorioPartidos.findByNombre("PRoto1").get().getFecha());
        assertEquals("Pista Nueva1", repositorioPartidos.findByNombre("PRoto2").get().getPista().getNombre());
        assertEquals(LocalDateTime.of(2024, 12,11, 14, 0), repositorioPartidos.findByNombre("PRoto2").get().getFecha());
        assertEquals("Pista Nueva1", repositorioPartidos.findByNombre("PRoto3").get().getPista().getNombre());
        assertEquals(LocalDateTime.of(2024, 12,11, 20, 0), repositorioPartidos.findByNombre("PRoto3").get().getFecha());
        assertEquals("Pista Nueva1", repositorioPartidos.findByNombre("PRoto4").get().getPista().getNombre());
        assertEquals(LocalDateTime.of(2024, 12,12, 8, 0), repositorioPartidos.findByNombre("PRoto4").get().getFecha());
        assertEquals("Pista Nueva3", repositorioPartidos.findByNombre("PRoto5").get().getPista().getNombre());
        assertEquals(LocalDateTime.of(2024, 12,11, 17, 0), repositorioPartidos.findByNombre("PRoto5").get().getFecha());
        assertEquals("Pista Nueva1", repositorioPartidos.findByNombre("PRoto6").get().getPista().getNombre());
        assertEquals(LocalDateTime.of(2024, 12,12, 19, 0), repositorioPartidos.findByNombre("PRoto6").get().getFecha());
        assertEquals("Pista Nueva1", repositorioPartidos.findByNombre("PRoto7").get().getPista().getNombre());
        assertEquals(LocalDateTime.of(2024, 12,13, 8, 0), repositorioPartidos.findByNombre("PRoto7").get().getFecha());
    }
}
