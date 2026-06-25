package com.tourplan.models;

public class Booking {
    private String bookingID;
    private String touristName;
    private String hotelName;
    private String checkInDate;
    private String checkOutDate;
    private int numberOfRooms;
    private double totalAmount;
    private boolean cancelled;
    
    public Booking(String bookingID, String touristName, String hotelName,
                  String checkInDate, String checkOutDate, int numberOfRooms, double totalAmount) {
        this.bookingID = bookingID;
        this.touristName = touristName;
        this.hotelName = hotelName;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.numberOfRooms = numberOfRooms;
        this.totalAmount = totalAmount;
        this.cancelled = false;
    }
    
    // ====== ALL GETTERS ======
    
    public String getBookingID() {
        return bookingID;
    }
    
    public String getTouristName() {
        return touristName;
    }
    
    public String getHotelName() {
        return hotelName;
    }
    
    public String getCheckInDate() {
        return checkInDate;
    }
    
    public String getCheckOutDate() {
        return checkOutDate;
    }
    
    // THIS METHOD WAS MISSING - NOW ADDED
    public int getNumberOfRooms() {
        return numberOfRooms;
    }
    
    // THIS METHOD WAS MISSING - NOW ADDED
    public double getTotalAmount() {
        return totalAmount;
    }
    
    // THIS METHOD WAS MISSING - NOW ADDED
    public boolean isCancelled() {
        return cancelled;
    }
    
    // ====== SETTERS ======
    
    public void setNumberOfRooms(int numberOfRooms) {
        this.numberOfRooms = numberOfRooms;
    }
    
    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }
    
    // THIS METHOD - CANCEL BOOKING
    public void cancelBooking() {
        this.cancelled = true;
    }
    
    public void setCancelled(boolean cancelled) {
        this.cancelled = cancelled;
    }
    
    @Override
    public String toString() {
        String status = cancelled ? "❌ Cancelled" : "✅ Active";
        return String.format("%s | %s | %s | Rooms:%d | Rs.%.0f | %s",
            bookingID, touristName, hotelName, numberOfRooms, totalAmount, status);
    }
}