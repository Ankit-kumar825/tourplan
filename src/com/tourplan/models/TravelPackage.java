
package com.tourplan.models;

public class TravelPackage {
    private String packageID;
    private String packageName;
    private String destination;
    private double price;
    private int duration;
    private double rating;
    private boolean transportIncluded;
    private int popularity;
    
    public TravelPackage(String packageID, String packageName, String destination,
                        double price, int duration, double rating, boolean transportIncluded) {
        this.packageID = packageID;
        this.packageName = packageName;
        this.destination = destination;
        this.price = price;
        this.duration = duration;
        this.rating = rating;
        this.transportIncluded = transportIncluded;
        this.popularity = 0;
    }
    
    // Getters
    public String getPackageID() { return packageID; }
    public String getPackageName() { return packageName; }
    public String getDestination() { return destination; }
    public double getPrice() { return price; }
    public int getDuration() { return duration; }
    public double getRating() { return rating; }
    public boolean isTransportIncluded() { return transportIncluded; }
    public int getPopularity() { return popularity; }
    
    // Setter
    public void incrementPopularity() { popularity++; }
    
    @Override
    public String toString() {
        String transport = transportIncluded ? "✓" : "✗";
        return String.format("%s - %s (Rs.%.0f, %d days, %.1f⭐)",
            packageName, destination, price, duration, rating);
    }
}