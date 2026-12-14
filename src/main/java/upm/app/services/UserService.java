package upm.app.services;

import upm.app.data.models.User;
import upm.app.data.repositories.UserRepository;

import upm.app.services.exceptions.DuplicateException;
import upm.app.services.exceptions.NotFoundException;

import java.util.List;
import java.util.Optional;

public class UserService {
    private final UserRepository repositorio;

    public UserService(UserRepository repositorio) {
        this.repositorio = repositorio;
    }

    public User create(User usuario) {
        if (this.repositorio.findByDni(usuario.getDni()).isPresent()) {
            throw new DuplicateException("El DNI " + usuario.getDni() + " ya existe.");
        }
        return this.repositorio.create(usuario);
    }

    public void delete(String dni) {
        Optional<User> usuario = repositorio.findByDni(dni);

        usuario.ifPresent(user -> repositorio.deleteById(user.getId()));
    }

    public List<User> findAll() {
        return repositorio.findAll();
    }

    public User login(String dni, String password) {
        Optional<User> usuario = this.repositorio.findByDni(dni);
        if (usuario.isEmpty() || !password.equals(usuario.get().getPassword())) {
            throw new NotFoundException("Dni o contraseña incorrectos");
        }
        return usuario.get();
    }
}
