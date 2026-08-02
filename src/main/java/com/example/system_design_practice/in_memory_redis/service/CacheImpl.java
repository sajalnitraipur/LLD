package com.example.system_design_practice.in_memory_redis.service;

import com.example.system_design_practice.in_memory_redis.model.Cache;
import com.example.system_design_practice.in_memory_redis.model.Dll;

import java.util.Map;

public class CacheImpl<K, V> implements Cache <K, V>{
    int capacity;
    Dll<K, V> dll;
    EvictionPolicy<K, V> evictionPolicy;
    Storage<K, V> storage;

    public CacheImpl(int n) {
        this.capacity = n;
        this.dll = new Dll<K,V>();
        this.evictionPolicy = new LruEvictionPolicy<K,V>(dll);
        this.storage = new StorageImpl<K, V>(n);

    }

    @Override
    public void put(K key, V value) {

        try {
            evictionPolicy.keyAccessed(key, value);
            storage.put(key, value);

        } catch (RuntimeException e) {
            K keyToBeRemoved = evictionPolicy.evict();
            storage.removeKey(keyToBeRemoved);
            storage.put(key, value);
            evictionPolicy.keyAccessed(key, value);
        }

    }

    @Override
    public void delete(K key) {
      storage.removeKey(key);
      dll.removeKey(key);
    }

    @Override
    public void clear() {

    }

    @Override
    public V get(K key) {
        if(storage.get(key) != null) {
            evictionPolicy.keyAccessed(key, storage.get(key));
            return storage.get(key);
        }
        return null;
    }
}
