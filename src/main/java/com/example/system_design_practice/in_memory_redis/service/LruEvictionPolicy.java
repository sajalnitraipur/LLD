package com.example.system_design_practice.in_memory_redis.service;

import com.example.system_design_practice.in_memory_redis.model.CacheModel;
import com.example.system_design_practice.in_memory_redis.model.Dll;

public class LruEvictionPolicy<K,V> implements EvictionPolicy<K, V> {

    Dll<K,V> dll;

    public LruEvictionPolicy(Dll<K,V> dll){
        this.dll = dll;
    }

    @Override
    public K evict() {

       return dll.remove();

    }

    @Override
    public void keyAccessed(K key, V value) {
        CacheModel<K,V> node = dll.mp.get(key);

        if(node != null) {
            dll.removeKey(key);
        }
        node = new CacheModel<K, V>(key, value);
        dll.addFront(node);

    }


}
