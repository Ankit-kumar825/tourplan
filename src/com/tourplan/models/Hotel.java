package com.tourplan.models;

public class Hotel {
    private String hotelID;
    private String name;
    private String city;
    private double pricePerNight;
    private double rating;
    private int availableRooms;
    private String hotelType;
    
    public Hotel(String hotelID, String name, String city, double pricePerNight,
                double rating, int availableRooms, String hotelType) {
        this.hotelID = hotelID;
        this.name = name;
        this.city = city;
        this.pricePerNight = pricePerNight;
        this.rating = rating;
        this.availableRooms = availableRooms;
        this.hotelType = hotelType;
    }
    
    // ====== ALL GETTERS ======
    
    public String getHotelID() {
        return hotelID;
    }
    
    public String getName() {
        return name;
    }
    
    public String getCity() {
        return city;
    }
    
    public double getPricePerNight() {
        return pricePerNight;
    }
    
    public double getRating() {
        return rating;
    }
    
    public int getAvailableRooms() {
        return availableRooms;
    }
    
    public String getHotelType() {
        return hotelType;
    }
    
    // ====== ROOM MANAGEMENT METHODS ======
    
    // THIS METHOD - DECREASE ROOMS
    public void decreaseRooms(int rooms) {
        this.availableRooms -= rooms;
        if (this.availableRooms < 0) {
            this.availableRooms = 0;
        }
    }
    
    // THIS METHOD - INCREASE ROOMS
    public void increaseRooms(int rooms) {
        this.availableRooms += rooms;
    }
    
    // Check if rooms available
    public boolean hasAvailableRooms(int rooms) {
        return this.availableRooms >= rooms;
    }
    
    @Override
    public String toString() {
        return String.format("%s (%s) - Rs.%.0f/night (%.1f⭐, %d rooms)",
            name, city, pricePerNight, rating, availableRooms);
    }
}