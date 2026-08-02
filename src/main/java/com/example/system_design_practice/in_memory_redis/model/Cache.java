package com.example.system_design_practice.in_memory_redis.model;

public interface Cache<K, V> {

    void put(K key, V value);

    void delete(K key);

    void clear();

    V get(K key);
    
}
