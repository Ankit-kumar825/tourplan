package com.tourplan.models;

public class Activity {
    private int activityID;
    private String name;
    private String description;
    private String location;
    private int duration;
    private double price;
    private String category;
    private int timeSlot;
    
    public Activity(int activityID, String name, String description, String location,
                   int duration, double price, String category, int timeSlot) {
        this.activityID = activityID;
        this.name = name;
        this.description = description;
        this.location = location;
        this.duration = duration;
        this.price = price;
        this.category = category;
        this.timeSlot = timeSlot;
    }
    
    public int getActivityID() { return activityID; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public String getLocation() { return location; }
    public int getDuration() { return duration; }
    public double getPrice() { return price; }
    public String getCategory() { return category; }
    public int getTimeSlot() { return timeSlot; }
    
    @Override
    public String toString() {
        return String.format("Activity[ID=%d, Name=%s, Location=%s, Duration=%dh, Price=Rs.%.2f]",
            activityID, name, location, duration, price);
    }
}