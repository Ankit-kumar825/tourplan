package com.tourplan.dsa.greedy_dp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

// M6 - CO6: Fractional Knapsack for optimizing travel budgets
public class FractionalKnapsack {
    
    // Inner class Item
    public static class Item {
        public int id;
        public String name;
        public double weight;
        public double value;
        
        public Item(int id, String name, double weight, double value) {
            this.id = id;
            this.name = name;
            this.weight = weight;
            this.value = value;
        }
        
        public double getValuePerWeight() {
            return value / weight;
        }
        
        @Override
        public String toString() {
            return String.format("Item[id=%d, name=%s, weight=%.2f, value=%.2f, ratio=%.2f]",
                id, name, weight, value, getValuePerWeight());
        }
    }
    
    // Fractional Knapsack - Greedy approach
    // Time Complexity: O(n log n)
    public static double maximizeValue(Item[] items, double capacity) {
        if (items == null || items.length == 0 || capacity <= 0) {
            return 0;
        }
        
        List<Item> itemList = new ArrayList<>();
        for (Item item : items) {
            itemList.add(item);
        }
        
        // Sort by value/weight ratio (descending)
        Collections.sort(itemList, new Comparator<Item>() {
            @Override
            public int compare(Item i1, Item i2) {
                return Double.compare(i2.getValuePerWeight(), i1.getValuePerWeight());
            }
        });
        
        double totalValue = 0;
        double remainingCapacity = capacity;
        
        for (Item item : itemList) {
            if (remainingCapacity >= item.weight) {
                // Take entire item
                totalValue += item.value;
                remainingCapacity -= item.weight;
            } else {
                // Take fraction of item
                double fraction = remainingCapacity / item.weight;
                totalValue += item.value * fraction;
                break;  // Capacity full
            }
        }
        
        return totalValue;
    }
    
    // Get selected items (with fractions)
    public static List<Item> getSelectedItems(Item[] items, double capacity) {
        List<Item> selected = new ArrayList<>();
        
        if (items == null || items.length == 0 || capacity <= 0) {
            return selected;
        }
        
        List<Item> itemList = new ArrayList<>();
        for (Item item : items) {
            itemList.add(item);
        }
        
        // Sort by ratio
        Collections.sort(itemList, new Comparator<Item>() {
            @Override
            public int compare(Item i1, Item i2) {
                return Double.compare(i2.getValuePerWeight(), i1.getValuePerWeight());
            }
        });
        
        double remainingCapacity = capacity;
        
        for (Item item : itemList) {
            if (remainingCapacity >= item.weight) {
                selected.add(item);
                remainingCapacity -= item.weight;
            } else if (remainingCapacity > 0) {
                // Add fractional item
                Item fractionalItem = new Item(
                    item.id,
                    item.name + " (partial)",
                    remainingCapacity,
                    item.value * (remainingCapacity / item.weight)
                );
                selected.add(fractionalItem);
                break;
            }
        }
        
        return selected;
    }
}