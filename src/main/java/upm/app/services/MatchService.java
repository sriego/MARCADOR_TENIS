package upm.app.services;

import upm.app.console.exceptions.BadRequestException;
import upm.app.data.models.Court;
import upm.app.data.models.Match;
import upm.app.data.repositories.CourtRepository;
import upm.app.data.repositories.MatchRepository;

import upm.app.data.repositories.UserRepository;
import upm.app.services.exceptions.DuplicateException;
import upm.app.services.exceptions.NotFoundException;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class MatchService {
    public final static int ENTRE_PARTIDOS = 3;
    public final static int HUECO = ENTRE_PARTIDOS*2;

    private final MatchRepository repositorioPartidos;
    private final UserRepository repositorioUsuarios;
    private final CourtRepository repositorioPistas;

    public MatchService(MatchRepository repositorioPartidos, UserRepository repositorioUsuarios, CourtRepository repositorioPistas) {
        this.repositorioPartidos = repositorioPartidos;
        this.repositorioUsuarios = repositorioUsuarios;
        this.repositorioPistas = repositorioPistas;
    }

    public Match create(String nombre, String dniTenistaA, String dniTenistaB, String nombrePista, LocalDateTime fecha) {
        if (this.repositorioPartidos.findByNombre(nombre).isPresent()) {
            throw new DuplicateException("El partido " + nombre + " ya existe.");
        }
        if (this.repositorioUsuarios.findByDni(dniTenistaA).isEmpty()) {
            throw new NotFoundException("No se ha encontrado tenista");
        }
        if (this.repositorioUsuarios.findByDni(dniTenistaB).isEmpty()) {
            throw new NotFoundException("No se ha encontrado tenista");
        }
        if (this.repositorioPistas.findByNombre(nombrePista).isEmpty()) {
            throw new NotFoundException("No se ha encontrado pista");
        }
        return this.repositorioPartidos.create(new Match(nombre, this.repositorioUsuarios.findByDni(dniTenistaA).get(), this.repositorioUsuarios.findByDni(dniTenistaB).get(), this.repositorioPistas.findByNombre(nombrePista).get(), fecha));
    }

    public List<Match> findAll() {
        return repositorioPartidos.findAll();
    }

    public void start(Integer id) {
        Optional<Match> partido = repositorioPartidos.read(id);
        if (partido.isEmpty()) {
            throw new NotFoundException("Este partido no existe.");
        }
        partido.get().start();
        repositorioPartidos.update(partido.get());
    }

    public Match read(Integer id) {
        Optional<Match> partido = this.repositorioPartidos.read(id);
        if (partido.isEmpty()) {
            throw new NotFoundException("Este partido no existe.");
        }
        return partido.get();
    }

    public Match score(Integer id, String ganadorPunto) {
        Optional<Match> partido = repositorioPartidos.read(id);
        if (partido.isEmpty()) {
            throw new NotFoundException("Este partido no existe.");
        }
        partido.get().score(ganadorPunto);
        repositorioPartidos.update(partido.get());
        return partido.get();
    }

    public void brokenCourt(String nombrePista){
        if (this.repositorioPistas.findByNombre(nombrePista).isEmpty()) {
            throw new NotFoundException("No se ha encontrado pista.");
        }

        Court rota = repositorioPistas.findByNombre(nombrePista).get();
        List<Court> allCourt = repositorioPistas.findAll();
        allCourt.remove(rota);

        if (allCourt.isEmpty()){
            throw new BadRequestException("No hay mas pistas a las que recolocar.");
        }

        List<Match> colocar = findByCourt(rota);
        int c = 0;

        while (c < allCourt.size() && !colocar.isEmpty()) {
            colocarPorPista(findByCourt(allCourt.get(c)), colocar);
            c++;
        }

        if (!colocar.isEmpty()){
            sobrantes(colocar,allCourt.get(0) );
        }
    }

    private List<Match> findByCourt(Court pista){
        return new ArrayList<>(this.repositorioPartidos.findAll().stream()
                .filter(partido -> partido.getPista().equals(pista))
                .sorted((mA, mB) -> mA.getFecha().compareTo(mB.getFecha()))
                .toList());
    }

    private boolean hayHueco(Match partido1, Match partido2){
        return Duration.between(partido1.getFecha(),partido2.getFecha()).compareTo(Duration.ofHours(HUECO)) >= 0;
    }
    private void colocarPorPista(List<Match> partidosPorPista, List<Match> colocar){
        int m1 = 0, m2 = 1;
        Match part;

        while (m2 < partidosPorPista.size() && !colocar.isEmpty()){
            if (hayHueco(partidosPorPista.get(m1), partidosPorPista.get(m2))){
                part = colocar.get(0);
                actualizarPartido(part,partidosPorPista.get(m1).getFecha(),partidosPorPista.get(m1).getPista());
                if (part.dentroHorario()){
                    colocar.remove(part);
                    partidosPorPista.add(m2, part);
                }else{
                    diaSiguiente(part,partidosPorPista.get(m1).getFecha() );
                    if (Duration.between(part.getFecha(),partidosPorPista.get(m2).getFecha()).compareTo(Duration.ofHours(ENTRE_PARTIDOS)) >= 0){
                        repositorioPartidos.update(part);
                        colocar.remove(part);
                        partidosPorPista.add(m2, part);
                    }
                }
            }
            m1++;
            m2++;
        }
    }
    private void actualizarPartido(Match part, LocalDateTime fecha, Court pista){
        part.setFecha(fecha.plusHours(ENTRE_PARTIDOS));
        part.setPista(pista);
        repositorioPartidos.update(part);
    }
    private void diaSiguiente(Match part, LocalDateTime fecha){
        part.setFecha(fecha.plusDays(1).withHour(Match.EMPIEZA.getHour()).withMinute(Match.EMPIEZA.getMinute()));
    }
    private void sobrantes(List<Match> colocar, Court pista){
        List<Match> matches = findByCourt(pista);
        LocalDateTime ultimaFecha;
        Match part;

        while (!colocar.isEmpty()){
            ultimaFecha = matches.get(matches.size()-1).getFecha();
            part = colocar.get(0);
            colocar.remove(part);
            actualizarPartido(part, ultimaFecha, pista);
            if (!part.dentroHorario()){
                diaSiguiente(part, ultimaFecha);
            }
            matches.add(part);
        }
    }
}
