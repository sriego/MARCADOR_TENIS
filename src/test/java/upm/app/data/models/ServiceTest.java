package upm.app.data.models;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ServiceTest {
    Service servicio = new Service();

    @BeforeEach
    void before() {
        servicio.start();
    }

    @Test
    void getJugadorTestService() {
        char serv = servicio.getJugador("service");
        assertEquals(serv, servicio.getServicioActual());
    }

    @Test
    void getJugadorTestRest() {
        char serv = servicio.getJugador("rest");
        assertEquals(servicio.getRestoActual(), serv);
    }

    @Test
    void nextServiceTest() {
        char serv = servicio.getServicioActual();
        char rest = servicio.getRestoActual();
        servicio.nextService();
        assertEquals(serv, servicio.getRestoActual());
        assertEquals(rest, servicio.getServicioActual());
    }
}
