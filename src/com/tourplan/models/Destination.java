package com.tourplan.models;

public class Destination {
    private int destinationID;
    private String name;
    private String state;
    private String country;
    private double rating;
    private String category;
    private String bestSeason;
    private double entryFee;
    private int visitCount;
    
    public Destination(int destinationID, String name, String state, String country,
                      double rating, String category, String bestSeason, double entryFee) {
        this.destinationID = destinationID;
        this.name = name;
        this.state = state;
        this.country = country;
        this.rating = rating;
        this.category = category;
        this.bestSeason = bestSeason;
        this.entryFee = entryFee;
        this.visitCount = 0;
    }
    
    // Getters
    public int getDestinationID() { return destinationID; }
    public String getName() { return name; }
    public String getState() { return state; }
    public String getCountry() { return country; }
    public double getRating() { return rating; }
    public String getCategory() { return category; }
    public String getBestSeason() { return bestSeason; }
    public double getEntryFee() { return entryFee; }
    public int getVisitCount() { return visitCount; }
    
    // Setter
    public void incrementVisitCount() { visitCount++; }
    
    @Override
    public String toString() {
        return String.format("%s (%s, %s)", name, state, country);
    }

	public int getPopularityScore() {
		// TODO Auto-generated method stub
		return 0;
	}

	public Object getLocation() {
		// TODO Auto-generated method stub
		return null;
	}
}