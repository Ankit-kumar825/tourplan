package com.tourplan.dsa.sorting;

import com.tourplan.models.Destination;
import java.util.List;

public class QuickSort {
    
    // Sort destinations by rating (descending)
    public static void sort(List<Destination> destinations, int low, int high) {
        if (low < high) {
            int pi = partition(destinations, low, high);
            sort(destinations, low, pi - 1);
            sort(destinations, pi + 1, high);
        }
    }
    
    private static int partition(List<Destination> destinations, int low, int high) {
        Destination pivot = destinations.get(high);
        int i = (low - 1);
        
        for (int j = low; j < high; j++) {
            if (destinations.get(j).getRating() > pivot.getRating()) {
                i++;
                swap(destinations, i, j);
            }
        }
        
        swap(destinations, i + 1, high);
        return i + 1;
    }
    
    private static void swap(List<Destination> destinations, int i, int j) {
        Destination temp = destinations.get(i);
        destinations.set(i, destinations.get(j));
        destinations.set(j, temp);
    }
    
    // Sort by price (ascending)
    public static void sortByPrice(List<Destination> destinations, int low, int high) {
        if (low < high) {
            int pi = partitionByPrice(destinations, low, high);
            sortByPrice(destinations, low, pi - 1);
            sortByPrice(destinations, pi + 1, high);
        }
    }
    
    private static int partitionByPrice(List<Destination> destinations, int low, int high) {
        Destination pivot = destinations.get(high);
        int i = (low - 1);
        
        for (int j = low; j < high; j++) {
            if (destinations.get(j).getEntryFee() < pivot.getEntryFee()) {
                i++;
                swap(destinations, i, j);
            }
        }
        
        swap(destinations, i + 1, high);
        return i + 1;
    }
    
    // Get top N by rating
    public static List<Destination> getTopN(List<Destination> destinations, int n) {
        if (destinations == null || destinations.isEmpty() || n <= 0) {
            return new java.util.ArrayList<>();
        }
        
        List<Destination> result = new java.util.ArrayList<>(destinations);
        
        if (n >= result.size()) {
            sort(result, 0, result.size() - 1);
            return result;
        }
        
        sort(result, 0, result.size() - 1);
        
        return result.subList(0, Math.min(n, result.size()));
    }
}