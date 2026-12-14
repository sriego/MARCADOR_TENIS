package upm.app.data.repositories;

import upm.app.data.models.Match;

import java.util.Optional;

public interface MatchRepository extends GenericRepository<Match> {
    Optional<Match> findByNombre(String nombre);
}