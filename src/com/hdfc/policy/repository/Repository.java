package com.hdfc.policy.repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class Repository<T> {
    private final Map<String, T> store = new ConcurrentHashMap<>();

    public void add(String id, T obj) { store.put(id, obj); }
    public T get(String id) { return store.get(id); }
    public T remove(String id) { return store.remove(id); }
    public Collection<T> listAll() { return Collections.unmodifiableCollection(store.values()); }
    public boolean contains(String id) { return store.containsKey(id); }
    public Map<String, T> asMap() { return Collections.unmodifiableMap(store); }
}
