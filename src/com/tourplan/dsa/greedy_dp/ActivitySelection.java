
package com.tourplan.dsa.greedy_dp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

// M6 - CO6: Activity Selection for scheduling daily travel activities
public class ActivitySelection {
    
    // Inner class Activity
    public static class Activity {
        public int id;
        public String name;
        public int startTime;   // in minutes from 00:00
        public int endTime;
        public double cost;
        
        public Activity(int id, String name, int startTime, int endTime, double cost) {
            this.id = id;
            this.name = name;
            this.startTime = startTime;
            this.endTime = endTime;
            this.cost = cost;
        }
        
        public int getId() {
            return id;
        }
        
        public String getName() {
            return name;
        }
        
        public int getStartTime() {
            return startTime;
        }
        
        public int getEndTime() {
            return endTime;
        }
        
        public double getCost() {
            return cost;
        }
        
        @Override
        public String toString() {
            return String.format("Activity[id=%d, name=%s, time=%d-%d, cost=%.2f]",
                id, name, startTime, endTime, cost);
        }
    }
    
    // Greedy Activity Selection - Maximum number of activities
    // Time Complexity: O(n log n)
    public static List<Activity> selectMaxActivities(List<Activity> activities) {
        if (activities == null || activities.isEmpty()) {
            return new ArrayList<>();
        }
        
        // Create a copy to avoid modifying original list
        List<Activity> activityList = new ArrayList<>(activities);
        
        // Sort by end time (ascending)
        Collections.sort(activityList, new Comparator<Activity>() {
            @Override
            public int compare(Activity a1, Activity a2) {
                return Integer.compare(a1.endTime, a2.endTime);
            }
        });
        
        List<Activity> selected = new ArrayList<>();
        
        // Select first activity
        selected.add(activityList.get(0));
        int lastEndTime = activityList.get(0).endTime;
        
        // Select remaining activities
        for (int i = 1; i < activityList.size(); i++) {
            Activity activity = activityList.get(i);
            
            // If activity starts after or at the time last activity ends
            if (activity.startTime >= lastEndTime) {
                selected.add(activity);
                lastEndTime = activity.endTime;
            }
        }
        
        return selected;
    }
    
    // Activity Selection with Budget Constraint
    // Time Complexity: O(n log n)
    public static List<Activity> selectWithBudget(List<Activity> activities, double budget) {
        if (activities == null || activities.isEmpty() || budget <= 0) {
            return new ArrayList<>();
        }
        
        List<Activity> activityList = new ArrayList<>(activities);
        
        // Sort by cost (ascending)
        Collections.sort(activityList, new Comparator<Activity>() {
            @Override
            public int compare(Activity a1, Activity a2) {
                return Double.compare(a1.cost, a2.cost);
            }
        });
        
        List<Activity> selected = new ArrayList<>();
        double totalCost = 0;
        
        for (Activity activity : activityList) {
            if (totalCost + activity.cost <= budget) {
                selected.add(activity);
                totalCost += activity.cost;
            }
        }
        
        return selected;
    }
    
    // Activity Selection with Priority (Value-based)
    public static List<Activity> selectByPriority(List<Activity> activities, double budget) {
        if (activities == null || activities.isEmpty() || budget <= 0) {
            return new ArrayList<>();
        }
        
        List<Activity> activityList = new ArrayList<>(activities);
        
        // Sort by duration (shorter activities first - more activities fit)
        Collections.sort(activityList, new Comparator<Activity>() {
            @Override
            public int compare(Activity a1, Activity a2) {
                int duration1 = a1.endTime - a1.startTime;
                int duration2 = a2.endTime - a2.startTime;
                return Integer.compare(duration1, duration2);
            }
        });
        
        List<Activity> selected = new ArrayList<>();
        double totalCost = 0;
        int lastEndTime = 0;
        
        for (Activity activity : activityList) {
            if (activity.startTime >= lastEndTime && totalCost + activity.cost <= budget) {
                selected.add(activity);
                totalCost += activity.cost;
                lastEndTime = activity.endTime;
            }
        }
        
        return selected;
    }
}