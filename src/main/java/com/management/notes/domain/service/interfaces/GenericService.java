package com.management.notes.domain.service.interfaces;

import java.util.List;
import java.util.Map;

public interface GenericService<T, ID> {
    T create(T t);
    T update(ID id, T t) throws Exception;
    List<T> getAll();
    T getById(ID id);
    void delete(ID id);
}
