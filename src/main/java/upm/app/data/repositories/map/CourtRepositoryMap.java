package upm.app.data.repositories.map;

import upm.app.data.models.Court;
import upm.app.data.repositories.CourtRepository;

import java.util.*;

public class CourtRepositoryMap extends GenericRepositoryMap<Court> implements CourtRepository {

    @Override
    public Optional<Court> findByNombre(String nombre) {
        for (Court entrada : this.findAll()) {
            if (entrada.getNombre().equals(nombre)) {
                return Optional.of(entrada);
            }
        }
        return Optional.empty();
    }

}
