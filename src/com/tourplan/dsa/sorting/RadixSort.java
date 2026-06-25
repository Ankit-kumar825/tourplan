package com.tourplan.dsa.sorting;

import com.tourplan.models.Destination;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class RadixSort {
    
    // Sort destinations by entry fee using Radix Sort
    public static List<Destination> sort(List<Destination> destinations) {
        if (destinations == null || destinations.isEmpty()) {
            return new ArrayList<>();
        }
        
        List<Destination> arr = new ArrayList<>(destinations);
        
        if (arr.size() <= 1) {
            return arr;
        }
        
        int max = getMaxFee(arr);
        
        for (int exp = 1; max / exp > 0; exp *= 10) {
            countSort(arr, exp);
        }
        
        return arr;
    }
    
    private static int getMaxFee(List<Destination> arr) {
        int max = (int) arr.get(0).getEntryFee();
        
        for (Destination d : arr) {
            int fee = (int) d.getEntryFee();
            if (fee > max) {
                max = fee;
            }
        }
        
        return max;
    }
    
    private static void countSort(List<Destination> arr, int exp) {
        List<Destination> output = new ArrayList<>(Collections.nCopies(arr.size(), null));
        int[] count = new int[10];
        
        for (int i = 0; i < 10; i++) {
            count[i] = 0;
        }
        
        for (Destination d : arr) {
            int digit = ((int) d.getEntryFee() / exp) % 10;
            count[digit]++;
        }
        
        for (int i = 1; i < 10; i++) {
            count[i] += count[i - 1];
        }
        
        for (int i = arr.size() - 1; i >= 0; i--) {
            int digit = ((int) arr.get(i).getEntryFee() / exp) % 10;
            output.set(count[digit] - 1, arr.get(i));
            count[digit]--;
        }
        
        for (int i = 0; i < arr.size(); i++) {
            arr.set(i, output.get(i));
        }
    }
    
    // Sort by rating (convert to integer)
    public static List<Destination> sortByRating(List<Destination> destinations) {
        if (destinations == null || destinations.isEmpty()) {
            return new ArrayList<>();
        }
        
        List<Destination> arr = new ArrayList<>(destinations);
        
        // Reverse for descending order
        arr.sort((a, b) -> Double.compare(b.getRating(), a.getRating()));
        
        return arr;
    }
}