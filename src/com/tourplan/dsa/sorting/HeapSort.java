package com.tourplan.dsa.sorting;

import com.tourplan.models.Destination;
import java.util.ArrayList;
import java.util.List;

public class HeapSort {
    
    public static List<Destination> getTopN(List<Destination> destinations, int n) {
        if (destinations == null || destinations.isEmpty() || n <= 0) {
            return new ArrayList<>();
        }
        
        List<Destination> arr = new ArrayList<>(destinations);
        
        if (n >= arr.size()) {
            sort(arr);
            return arr;
        }
        
        sort(arr);
        
        return arr.subList(0, Math.min(n, arr.size()));
    }
    
    public static void sort(List<Destination> arr) {
        if (arr == null || arr.size() <= 1) {
            return;
        }
        
        int n = arr.size();
        
        // Build heap
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i);
        }
        
        // Extract elements
        for (int i = n - 1; i > 0; i--) {
            Destination temp = arr.get(0);
            arr.set(0, arr.get(i));
            arr.set(i, temp);
            
            heapify(arr, i, 0);
        }
    }
    
    private static void heapify(List<Destination> arr, int n, int i) {
        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;
        
        if (left < n && arr.get(left).getRating() > arr.get(largest).getRating()) {
            largest = left;
        }
        
        if (right < n && arr.get(right).getRating() > arr.get(largest).getRating()) {
            largest = right;
        }
        
        if (largest != i) {
            Destination temp = arr.get(i);
            arr.set(i, arr.get(largest));
            arr.set(largest, temp);
            
            heapify(arr, n, largest);
        }
    }
}