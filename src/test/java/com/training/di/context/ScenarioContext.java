package com.training.di.context;

import java.util.HashMap;
import java.util.Map;

public class ScenarioContext {

    // Stores scenario-level data (shared across all step classes)
    private final Map<String, Object> data = new HashMap<>();

    // Save any value using a key
    public void set(String key, Object value) {
        data.put(key, value);
    }

    // Read value back using the same key
    public Object get(String key) {
        return data.get(key);
    }

    // Optional helper to check if key exists
    public boolean contains(String key) {
        return data.containsKey(key);
    }

    // Clear all stored values (useful for cleanup)
    public void clear() {
        data.clear();
    }
}