package com.example.system_design_practice.in_memory_redis;

import com.example.system_design_practice.in_memory_redis.model.Cache;
import com.example.system_design_practice.in_memory_redis.service.CacheImpl;

public class Main {

    public static void main(String[] args) {
        Cache<Integer, Integer> cache = new CacheImpl<>(3);

        cache.put(1, 2);
        System.out.println(cache.get(1));
        cache.put(1, 3);
        System.out.println(cache.get(1));
        cache.put(2, 3);
        System.out.println(cache.get(2));
        cache.put(3, 3);
        System.out.println(cache.get(3));
        cache.put(4, 5);
        System.out.println(cache.get(1));
    }
}
