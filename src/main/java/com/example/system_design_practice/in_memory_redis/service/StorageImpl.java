package com.example.system_design_practice.in_memory_redis.service;

import com.example.system_design_practice.in_memory_redis.exception.MemoryFullException;

import java.util.HashMap;
import java.util.Map;

public class StorageImpl<K, V> implements Storage<K,V>{
    public Map<K, V> map = new HashMap<>();
    public int cap;

    StorageImpl(int n){
        this.cap = n;
    }

    @Override
    public void put(K key, V value) {

        map.put(key, value);
        if(map.size() > this.cap){
            throw new MemoryFullException("Storage full");
        }

    }

    @Override
    public V get(K key) {
        if(map.containsKey(key)){
            return map.get(key);
        }
        return null;
    }

    @Override
    public void removeKey(K key){
        map.remove(key);
    }
}
