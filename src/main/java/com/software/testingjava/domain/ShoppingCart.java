package com.software.testingjava.domain;

import java.util.HashMap;
import java.util.Map;

public class ShoppingCart {

    private final Map<String, Integer> items = new HashMap<>();

    public void addItem(String code, int qty) {
        items.put(code, items.getOrDefault(code, 0) + qty);
    }

    public boolean containsItem(String code) {
        return items.containsKey(code);
    }

    public int getTotalQuantity() {
        return items.values().stream().mapToInt(i -> i).sum();
    }
}