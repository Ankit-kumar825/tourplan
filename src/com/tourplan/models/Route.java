package com.tourplan.models;

public class Route {
    private int routeID;
    private String source;
    private String destination;
    private double distance;
    private double travelCost;
    private String transportType;
    private String travelTime;
    
    public Route(int routeID, String source, String destination, double distance,
                double travelCost, String transportType, String travelTime) {
        this.routeID = routeID;
        this.source = source;
        this.destination = destination;
        this.distance = distance;
        this.travelCost = travelCost;
        this.transportType = transportType;
        this.travelTime = travelTime;
    }
    
    // Getters
    public int getRouteID() { return routeID; }
    public String getSource() { return source; }
    public String getDestination() { return destination; }
    public double getDistance() { return distance; }
    public double getTravelCost() { return travelCost; }
    public String getTransportType() { return transportType; }
    public String getTravelTime() { return travelTime; }
    
    @Override
    public String toString() {
        return String.format("%s → %s = %.0f KM (%s, Rs.%.0f)",
            source, destination, distance, transportType, travelCost);
    }
}