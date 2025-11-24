package com.unimanager.repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public abstract class Repository<T, ID> {
    protected final Map<ID, T> storage = new ConcurrentHashMap<>();

    public void add(ID id, T entity) {
        storage.put(id, entity);
    }

    public Optional<T> findById(ID id) {
        return Optional.ofNullable(storage.get(id));
    }

    public List<T> findAll() {
        return new ArrayList<>(storage.values());
    }

    public boolean remove(ID id) {
        return storage.remove(id) != null;
    }

    public int count() {
        return storage.size();
    }

    public void clear() {
        storage.clear();
    }

    public boolean exists(ID id) {
        return storage.containsKey(id);
    }

    public void update(ID id, T entity) {
        if (storage.containsKey(id)) {
            storage.put(id, entity);
        } else {
            throw new NoSuchElementException("Entity with ID " + id + " not found");
        }
    }

    public List<T> findAll(int limit, int offset) {
        return storage.values().stream()
                .skip(offset)
                .limit(limit)
                .toList();
    }
}