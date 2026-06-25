
package com.tourplan.dsa.greedy_dp;

import java.util.*;

// M6 - CO6: Longest Increasing Subsequence for analyzing tourism growth trends
public class LongestIncreasingSubsequence {
    
    // DP Solution - O(n^2)
    public static int lengthOfLIS(int[] nums) {
        if (nums == null || nums.length == 0) return 0;
        
        int n = nums.length;
        int[] dp = new int[n];
        Arrays.fill(dp, 1);
        
        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (nums[j] < nums[i]) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }
        }
        
        int max = 0;
        for (int len : dp) {
            max = Math.max(max, len);
        }
        
        return max;
    }
    
    // Binary Search Solution - O(n log n)
    public static int lengthOfLISOptimized(int[] nums) {
        if (nums == null || nums.length == 0) return 0;
        
        List<Integer> tails = new ArrayList<>();
        
        for (int num : nums) {
            int pos = Collections.binarySearch(tails, num);
            if (pos < 0) pos = -(pos + 1);
            
            if (pos == tails.size()) {
                tails.add(num);
            } else {
                tails.set(pos, num);
            }
        }
        
        return tails.size();
    }
    
    // Get the actual LIS
    public static List<Integer> getLIS(int[] nums) {
        if (nums == null || nums.length == 0) return new ArrayList<>();
        
        int n = nums.length;
        int[] dp = new int[n];
        int[] prev = new int[n];
        Arrays.fill(dp, 1);
        Arrays.fill(prev, -1);
        
        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (nums[j] < nums[i] && dp[j] + 1 > dp[i]) {
                    dp[i] = dp[j] + 1;
                    prev[i] = j;
                }
            }
        }
        
        int maxIdx = 0;
        for (int i = 1; i < n; i++) {
            if (dp[i] > dp[maxIdx]) {
                maxIdx = i;
            }
        }
        
        List<Integer> lis = new ArrayList<>();
        int idx = maxIdx;
        while (idx != -1) {
            lis.add(nums[idx]);
            idx = prev[idx];
        }
        
        Collections.reverse(lis);
        return lis;
    }
}