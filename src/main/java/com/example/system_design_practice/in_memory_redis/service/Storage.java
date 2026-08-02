package com.example.system_design_practice.in_memory_redis.service;

public interface Storage<K, V> {

    void put(K key, V value);

    V get(K key);

    void removeKey(K key);
}
