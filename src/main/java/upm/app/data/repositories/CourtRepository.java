package upm.app.data.repositories;

import upm.app.data.models.Court;

import java.util.Optional;

public interface CourtRepository extends GenericRepository<Court> {
    Optional<Court> findByNombre(String nombre);
}
