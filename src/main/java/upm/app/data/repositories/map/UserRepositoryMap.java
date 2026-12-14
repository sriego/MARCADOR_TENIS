package upm.app.data.repositories.map;

import upm.app.data.models.User;
import upm.app.data.repositories.UserRepository;

import java.util.*;

public class UserRepositoryMap extends GenericRepositoryMap<User> implements UserRepository {
    @Override
    public Optional<User> findByDni(String dni) {
        for (User entrada : this.findAll()) {
            if (entrada.getDni().equals(dni)) {
                return Optional.of(entrada);
            }
        }
        return Optional.empty();
    }
}


