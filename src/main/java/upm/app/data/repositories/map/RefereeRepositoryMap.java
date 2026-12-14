package upm.app.data.repositories.map;

import upm.app.data.models.Referee;
import upm.app.data.repositories.RefereeRepository;

import java.util.Optional;

public class RefereeRepositoryMap extends GenericRepositoryMap<Referee> implements RefereeRepository {
    @Override
    public Optional<Referee> findByCodigo(int codigo) {
        for (Referee entrada : this.findAll()) {
            if (entrada.getCodigo() == codigo) {
                return Optional.of(entrada);
            }
        }
        return Optional.empty();
    }
}
