
package com.tourplan.dsa.greedy_dp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// M6 - CO6: 0/1 Knapsack for selecting travel packages within budget
public class Knapsack01 {
    
    // Inner class TravelPackage
    public static class TravelPackage {
        public int id;
        public String name;
        public double cost;
        public double value;  // satisfaction/utility score
        
        public TravelPackage(int id, String name, double cost, double value) {
            this.id = id;
            this.name = name;
            this.cost = cost;
            this.value = value;
        }
        
        public int getId() {
            return id;
        }
        
        public String getName() {
            return name;
        }
        
        public double getCost() {
            return cost;
        }
        
        public double getValue() {
            return value;
        }
        
        @Override
        public String toString() {
            return String.format("Package[id=%d, name=%s, cost=%.2f, value=%.2f]",
                id, name, cost, value);
        }
    }
    
    // 0/1 Knapsack - DP Solution
    // Time Complexity: O(n * W)
    // Space Complexity: O(n * W)
    public static double maxDifficulty(TravelPackage[] packages, double budget) {
        if (packages == null || packages.length == 0 || budget <= 0) {
            return 0;
        }
        
        int n = packages.length;
        int W = (int) budget;  // Convert to integer for DP table
        
        // dp[i][w] = max value with first i items and weight limit w
        long[][] dp = new long[n + 1][W + 1];
        
        // Build table dp[][] in bottom up manner
        for (int i = 1; i <= n; i++) {
            TravelPackage pkg = packages[i - 1];
            int weight = (int) pkg.cost;
            int value = (int) pkg.value;
            
            for (int w = 0; w <= W; w++) {
                // Don't take package
                dp[i][w] = dp[i - 1][w];
                
                // Take package if possible and gives better value
                if (weight <= w) {
                    dp[i][w] = Math.max(dp[i][w], dp[i - 1][w - weight] + value);
                }
            }
        }
        
        return dp[n][W];
    }
    
    // Get selected packages (backtracking)
    public static List<TravelPackage> getSelectedPackages(TravelPackage[] packages, double budget) {
        List<TravelPackage> selected = new ArrayList<>();
        
        if (packages == null || packages.length == 0 || budget <= 0) {
            return selected;
        }
        
        int n = packages.length;
        int W = (int) budget;
        
        // Build DP table
        long[][] dp = new long[n + 1][W + 1];
        
        for (int i = 1; i <= n; i++) {
            TravelPackage pkg = packages[i - 1];
            int weight = (int) pkg.cost;
            int value = (int) pkg.value;
            
            for (int w = 0; w <= W; w++) {
                dp[i][w] = dp[i - 1][w];
                
                if (weight <= w) {
                    dp[i][w] = Math.max(dp[i][w], dp[i - 1][w - weight] + value);
                }
            }
        }
        
        // Backtrack to find selected packages
        int w = W;
        for (int i = n; i > 0; i--) {
            // If this package was included
            if (dp[i][w] != dp[i - 1][w]) {
                selected.add(packages[i - 1]);
                w -= (int) packages[i - 1].cost;
            }
        }
        
        // Reverse to get original order
        Collections.reverse(selected);
        
        return selected;
    }
    
    // Get total cost of selected packages
    public static double getTotalCost(TravelPackage[] packages, double budget) {
        List<TravelPackage> selected = getSelectedPackages(packages, budget);
        double total = 0;
        
        for (TravelPackage pkg : selected) {
            total += pkg.cost;
        }
        
        return total;
    }
    
    // Get total value of selected packages
    public static double getTotalValue(TravelPackage[] packages, double budget) {
        List<TravelPackage> selected = getSelectedPackages(packages, budget);
        double total = 0;
        
        for (TravelPackage pkg : selected) {
            total += pkg.value;
        }
        
        return total;
    }
    
    // Get number of packages selected
    public static int getPackageCount(TravelPackage[] packages, double budget) {
        List<TravelPackage> selected = getSelectedPackages(packages, budget);
        return selected.size();
    }
    
    // Recursive solution (exponential time - for small inputs only)
    public static double knapsackRecursive(TravelPackage[] packages, double budget, int n) {
        if (n == 0 || budget <= 0) {
            return 0;
        }
        
        TravelPackage pkg = packages[n - 1];
        int weight = (int) pkg.cost;
        int value = (int) pkg.value;
        
        // If weight exceeds budget, skip this package
        if (weight > budget) {
            return knapsackRecursive(packages, budget, n - 1);
        }
        
        // Return max of including or excluding this package
        return Math.max(
            knapsackRecursive(packages, budget, n - 1),  // Exclude
            value + knapsackRecursive(packages, budget - weight, n - 1)  // Include
        );
    }
}