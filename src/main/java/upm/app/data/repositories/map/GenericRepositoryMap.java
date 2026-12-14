package upm.app.data.repositories.map;

import upm.app.data.models.Entity;
import upm.app.data.repositories.GenericRepository;

import java.util.*;

public class GenericRepositoryMap<T extends Entity> implements GenericRepository<T> {
    private final Map<Integer, T> map;
    private int id;

    public GenericRepositoryMap() {
        this.map = new HashMap<>();
        this.id = 1;
    }

    @Override
    public T create(T entidad) {
        entidad.setId(this.id);
        this.map.put(this.id, entidad);
        this.id++;
        return entidad;
    }

    @Override
    public T update(T entidad) {
        if (this.map.containsKey(entidad.getId())) {
            this.map.put(entidad.getId(), entidad);
        }
        return entidad;
    }

    @Override
    public Optional<T> read(Integer id) {
        return Optional.ofNullable(this.map.get(id));
    }

    @Override
    public void deleteById(Integer id) {
        this.map.remove(id);
    }

    @Override
    public List<T> findAll() {
        return new ArrayList<>(map.values());
    }
}
