package com.example.system_design_practice.in_memory_redis.model;

public class CacheModel<K, V> {
    public K key;
    public V value;
    public CacheModel<K, V> next, prev;

    public CacheModel(K key, V value){
        this.key = key;
        this.value = value;
        next = null;
        prev = null;

    }
}
