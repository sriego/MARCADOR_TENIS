package upm.app.data.repositories;

import upm.app.data.models.Referee;

import java.util.Optional;

public interface RefereeRepository extends GenericRepository<Referee> {
    Optional<Referee> findByCodigo(int codigo);
}
