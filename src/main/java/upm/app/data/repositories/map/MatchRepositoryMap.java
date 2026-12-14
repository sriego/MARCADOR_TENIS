package upm.app.data.repositories.map;

import upm.app.data.models.Match;
import upm.app.data.repositories.MatchRepository;

import java.util.Optional;

public class MatchRepositoryMap extends GenericRepositoryMap<Match> implements MatchRepository {
    @Override
    public Optional<Match> findByNombre(String nombre) {
        for (Match entrada : this.findAll()) {
            if (entrada.getNombre().equals(nombre)) {
                return Optional.of(entrada);
            }
        }
        return Optional.empty();
    }
}