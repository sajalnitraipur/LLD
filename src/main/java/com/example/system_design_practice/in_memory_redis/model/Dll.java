package com.example.system_design_practice.in_memory_redis.model;

import java.util.HashMap;
import java.util.Map;

public class Dll<K, V>{

    public CacheModel<K, V> head, tail;
    public Map<K, CacheModel<K, V>> mp;

    public Dll(){
        head = new CacheModel<K,V>(null, null);
        tail = new CacheModel<K,V>(null, null);

        head.next = tail;
        tail.prev = head;
        this.mp = new HashMap<>();

    }

    public void addFront(CacheModel<K,V> cacheModel){
        cacheModel.next = head.next;
        cacheModel.prev = head;
        head.next.prev = cacheModel;
        head.next = cacheModel;
        mp.put(cacheModel.key, cacheModel);
    }

    public K remove() {
        if(head.next == tail){
            // empty
            return null;
        }
        CacheModel<K,V> cacheModelToBeDeleted = tail.prev;
        cacheModelToBeDeleted.prev.next = tail;
        tail.prev = cacheModelToBeDeleted.prev;
        cacheModelToBeDeleted.next = null;
        cacheModelToBeDeleted.prev = null;
        mp.remove(cacheModelToBeDeleted.key);
        return cacheModelToBeDeleted.key;
    }

    public void removeKey(K key){

        CacheModel<K,V> cacheModelToBeDeleted = mp.get(key);

        if(head.next == tail){
            // empty
            return ;
        }

        cacheModelToBeDeleted.next.prev = cacheModelToBeDeleted.prev;
        cacheModelToBeDeleted.prev.next = cacheModelToBeDeleted.next;
        cacheModelToBeDeleted.next = null;
        cacheModelToBeDeleted.prev = null;
        mp.remove(cacheModelToBeDeleted.key);

    }



}
