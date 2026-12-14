package upm.app.data.repositories;

import upm.app.data.models.Court;
import upm.app.data.models.Match;
import upm.app.data.models.User;
import upm.app.data.models.Referee;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class TennisSeeder {
    private final UserRepository repositorioUser;
    private final CourtRepository repositorioPista;
    private final MatchRepository repositorioPartido;
    private final RefereeRepository repositorioArbitro;

    public TennisSeeder(UserRepository repositorioUser, CourtRepository repositorioPista, MatchRepository repositorioPartido, RefereeRepository repositorioArbitro) {
        this.repositorioUser = repositorioUser;
        this.repositorioPista = repositorioPista;
        this.repositorioPartido = repositorioPartido;
        this.repositorioArbitro = repositorioArbitro;
    }

    public void seed() {
        User[] usuarios = {
                new User("12345678A", "UsuarioA", 123456789, 20, "FEMENINO", "usuario1"),
                new User("12345678B", "UsuarioB", 234567890, 30, "MASCULINO", "usuario2"),
                new User("12345678C", "UsuarioC", 345678901, 40, "FEMENINO", "usuario3")
        };
        for (int i = 0; i < usuarios.length; i++) {
            usuarios[i] = this.repositorioUser.create(usuarios[i]);
        }

        Court[] pistas = {
                new Court("Pista 1", "Calle 1", true),
                new Court("Pista 2", "Calle 2", false),
                new Court("Pista 3", "Calle 3", true)
        };
        for (int i = 0; i < pistas.length; i++) {
            pistas[i] = this.repositorioPista.create(pistas[i]);
        }

        Match[] partidos = {
                new Match("Partido 1", usuarios[0], usuarios[1], pistas[0], LocalDateTime.of(2024, 11, 3, 8, 0)),
                new Match("Partido 2", usuarios[1], usuarios[2], pistas[1], LocalDateTime.of(2024, 11, 4, 14, 0)),
                new Match("Partido 3", usuarios[2], usuarios[0], pistas[2], LocalDateTime.of(2024, 11, 5, 20,0))

        };
        for (int i = 0; i < partidos.length; i++) {
            partidos[i] = this.repositorioPartido.create(partidos[i]);
        }
        Referee[] arbitros = {
                new Referee("12345678R", "ArbitroA", 456789012, 23, "FEMENINO", "arbitro1", 27, "nacional"),
                new Referee("12345678E", "ArbitroB", 567890123, 35, "MASCULINO", "arbitro2", 43, "oro"),
                new Referee("12345678F", "ArbitroC", 678901234, 41, "FEMENINO", "arbitro3", 52, "plata")
        };
        for (int i = 0; i < arbitros.length; i++) {
            arbitros[i] = this.repositorioArbitro.create(arbitros[i]);
        }
    }
}