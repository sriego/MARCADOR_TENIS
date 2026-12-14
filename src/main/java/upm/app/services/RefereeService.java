package upm.app.services;

import upm.app.data.models.Referee;
import upm.app.data.repositories.RefereeRepository;
import upm.app.services.exceptions.DuplicateException;
import upm.app.services.exceptions.NotFoundException;

import java.util.List;
import java.util.Optional;

public class RefereeService {
    private final RefereeRepository repositorio;

    public RefereeService(RefereeRepository repositorio) {
        this.repositorio = repositorio;
    }

    public Referee create(Referee arbitro) {
        if (this.repositorio.findByCodigo(arbitro.getCodigo()).isPresent()) {
            throw new DuplicateException("El Codigo " + arbitro.getCodigo() + " ya existe.");
        }
        return this.repositorio.create(arbitro);
    }

    public void delete(Integer codigo) {
        Optional<Referee> arbitro = repositorio.findByCodigo(codigo);
        arbitro.ifPresent(arb -> repositorio.deleteById(arb.getId()));
    }

    public List<Referee> findAll() {
        return repositorio.findAll();
    }

    public Referee login(int codigo, String password) {
        Optional<Referee> arbitro = this.repositorio.findByCodigo(codigo);
        if (arbitro.isEmpty() || !password.equals(arbitro.get().getPassword())) {
            throw new NotFoundException("Codigo o contraseña incorrectos");
        }
        return arbitro.get();
    }

}
