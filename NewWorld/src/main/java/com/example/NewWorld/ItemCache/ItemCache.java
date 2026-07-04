package com.example.NewWorld.ItemCache;

import com.example.NewWorld.entity.Items;
import org.springframework.stereotype.Component;

import java.util.LinkedHashMap;
import java.util.Map;

@Component
public class ItemCache {
    private final Map<Integer, Items> cache;
    public Items get(int id) {
        return cache.get(id);
    }

    public void put(int id, Items item) {
        cache.put(id, item);
    }

    public void remove(int id) {
        cache.remove(id);
    }

    public boolean contains(int id) {
        return cache.containsKey(id);
    }

    private static final int CAPACITY = 3;

    public ItemCache() {
        cache = new LinkedHashMap<>(CAPACITY, 0.75f, true) {
            @Override
            protected boolean removeEldestEntry(Map.Entry<Integer, Items> eldest) {
                return size() > CAPACITY;
            }
        };
    }
}


