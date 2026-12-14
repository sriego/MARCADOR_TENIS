package upm.app.services;

import upm.app.data.models.Court;
import upm.app.data.repositories.CourtRepository;
import upm.app.services.exceptions.DuplicateException;

import java.util.List;
import java.util.Optional;

public class CourtService {
    private final CourtRepository repositorio;

    public CourtService(CourtRepository repositorio) {
        this.repositorio = repositorio;
    }

    public Court create(Court pista) {
        if (this.repositorio.findByNombre(pista.getNombre()).isPresent()) {
            throw new DuplicateException("La pista con Nombre '" + pista.getNombre() + "' ya existe.");
        }
        return this.repositorio.create(pista);
    }

    public void delete(String nombre) {
        Optional<Court> pista = repositorio.findByNombre(nombre);
        pista.ifPresent(court -> repositorio.deleteById(court.getId()));
    }

    public List<Court> findAll() {
        return repositorio.findAll();
    }
}
