package com.example.system_design_practice.in_memory_redis.service;

public interface EvictionPolicy<K, V> {

    public K evict();

    void keyAccessed(K key, V value);

}
