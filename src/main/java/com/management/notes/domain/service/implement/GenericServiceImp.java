package com.management.notes.domain.service.implement;

import com.management.notes.data.repository.GenericRepository;
import com.management.notes.domain.service.interfaces.GenericService;
import jakarta.persistence.EntityNotFoundException;

import java.util.List;


public abstract class GenericServiceImp<T, ID> implements GenericService<T, ID> {

    protected abstract GenericRepository<T, ID> getRepository();

    @Override
    public T create(T t) {
        return getRepository().save(t);
    }

    @Override
    public T update(ID id, T t) throws Exception {
        getRepository().findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Entity with ID " + id + " not found"));
        return getRepository().save(t);
    }

    @Override
    public List<T> getAll() {
        return getRepository().findAll();
    }

    @Override
    public T getById(ID id) {
        return getRepository().findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Entity with ID " + id + " not found"));
    }

    @Override
    public void delete(ID id) {
        if (!getRepository().existsById(id)) {
            throw new EntityNotFoundException("Entity with ID " + id + " not found");
        }

        getRepository().deleteById(id);
    }
}
